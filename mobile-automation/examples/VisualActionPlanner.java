package portfolio.mobile;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.LongSupplier;

/** One planner per interaction sequence. Capture, inference and taps belong to the caller. */
public final class VisualActionPlanner {
    public static final double DEFAULT_ERROR_THRESHOLD = 0.85;
    public static final double DEFAULT_CONTROL_THRESHOLD = 0.80;
    public static final int DEFAULT_MAX_OBSERVATIONS = 60;
    public static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(30);

    public enum Action { TAP, WAIT, STOP_ERROR, STOP_RETRY_LIMIT, STOP_TIMEOUT, STOP_OBSERVATION_LIMIT }
    public static final class Detection {
        public final String label;
        public final double confidence;
        public final int left, top, right, bottom;
        public Detection(String label, double confidence, int left, int top, int right, int bottom) {
            this.label = label; this.confidence = confidence;
            this.left = left; this.top = top; this.right = right; this.bottom = bottom;
        }
    }
    public static final class Decision {
        public final Action action;
        public final Integer x, y;
        public final String reason;
        private Decision(Action action, Integer x, Integer y, String reason) {
            this.action = action; this.x = x; this.y = y; this.reason = reason;
        }
    }
    private final int maxAttempts, maxObservations;
    private final long timeoutNanos, startedAt;
    private final double errorThreshold, controlThreshold;
    private final LongSupplier nanoClock;
    private int attempts, observations;
    private String lastTappedState;
    private Decision terminal;

    public VisualActionPlanner(int maxAttempts) {
        this(maxAttempts, DEFAULT_MAX_OBSERVATIONS, DEFAULT_TIMEOUT,
                DEFAULT_ERROR_THRESHOLD, DEFAULT_CONTROL_THRESHOLD, System::nanoTime);
    }

    /** nanoClock must be monotonic; inject a fake clock for deterministic tests. */
    public VisualActionPlanner(int maxAttempts, int maxObservations, Duration timeout,
                               double errorThreshold, double controlThreshold, LongSupplier nanoClock) {
        if (maxAttempts < 1 || maxObservations < 1 || timeout == null
                || timeout.isZero() || timeout.isNegative() || nanoClock == null
                || !validThreshold(errorThreshold) || !validThreshold(controlThreshold)) {
            throw new IllegalArgumentException("Positive limits, finite thresholds and a clock are required");
        }
        this.maxAttempts = maxAttempts;
        this.maxObservations = maxObservations;
        this.timeoutNanos = timeout.toNanos();
        this.errorThreshold = errorThreshold;
        this.controlThreshold = controlThreshold;
        this.nanoClock = nanoClock;
        this.startedAt = nanoClock.getAsLong();
    }

    public Decision decide(List<Detection> detections, String stateSignature,
                           int imageWidth, int imageHeight) {
        if (detections == null || stateSignature == null || stateSignature.isEmpty()
                || imageWidth <= 0 || imageHeight <= 0) {
            throw new IllegalArgumentException("Detections and valid capture metadata are required");
        }
        if (terminal != null) return terminal;
        // Every call is bounded, including WAIT with no detections or an unchanged screen.
        if (nanoClock.getAsLong() - startedAt >= timeoutNanos) {
            return stop(Action.STOP_TIMEOUT, "Sequence deadline reached");
        }
        if (observations >= maxObservations) {
            return stop(Action.STOP_OBSERVATION_LIMIT, "Observation budget exhausted");
        }
        observations++;
        List<Detection> valid = new ArrayList<>();
        for (Detection d : detections) {
            if (d != null && Double.isFinite(d.confidence)
                    && d.confidence >= 0 && d.confidence <= 1
                    && d.left >= 0 && d.top >= 0 && d.right > d.left
                    && d.bottom > d.top && d.right <= imageWidth
                    && d.bottom <= imageHeight) valid.add(d);
        }
        if (best(valid, "error", errorThreshold) != null) {
            return stop(Action.STOP_ERROR, "Error candidate requires evidence review");
        }
        if (attempts >= maxAttempts) {
            return stop(Action.STOP_RETRY_LIMIT, "Tap budget exhausted");
        }
        if (stateSignature.equals(lastTappedState)) {
            return outcome(Action.WAIT, "Wait for meaningful screen change");
        }
        Detection target = best(valid, "continue", controlThreshold);
        if (target == null) target = best(valid, "start", controlThreshold);
        if (target == null) return outcome(Action.WAIT, "No eligible control detected");
        // Issuing a TAP reserves an attempt. A failed tap is not silently refunded.
        lastTappedState = stateSignature;
        attempts++;
        return new Decision(Action.TAP, target.left + (target.right - target.left) / 2,
                target.top + (target.bottom - target.top) / 2, "Detected " + target.label);
    }
    private static boolean validThreshold(double value) {
        return Double.isFinite(value) && value >= 0 && value <= 1;
    }
    private static Detection best(List<Detection> items, String label, double minimum) {
        return items.stream().filter(d -> label.equals(d.label) && d.confidence >= minimum)
                .max(Comparator.comparingDouble(d -> d.confidence)).orElse(null);
    }
    private Decision stop(Action action, String reason) {
        terminal = outcome(action, reason);
        return terminal;
    }
    private static Decision outcome(Action action, String reason) {
        return new Decision(action, null, null, reason);
    }
}
