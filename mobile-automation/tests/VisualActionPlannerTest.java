package portfolio.mobile;

import java.time.Duration;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import static portfolio.mobile.VisualActionPlanner.Action.*;
import portfolio.mobile.VisualActionPlanner.Detection;
import portfolio.mobile.VisualActionPlanner.Decision;

/** Dependency-free unit checks. Failures throw AssertionError and fail the process. */
public final class VisualActionPlannerTest {
    private static int passed;
    private static final List<Detection> EMPTY = Collections.emptyList();
    private static Detection detection(String label, double confidence) {
        return new Detection(label, confidence, 10, 20, 50, 60);
    }
    private static VisualActionPlanner planner(AtomicLong clock, int taps, int observations, double threshold) {
        return new VisualActionPlanner(taps, observations, Duration.ofSeconds(1), threshold, 0.8, clock::get);
    }
    private static Decision decide(VisualActionPlanner planner, String state, Detection... detections) {
        return planner.decide(Arrays.asList(detections), state, 100, 100);
    }
    private static void equal(Object expected, Object actual) {
        if (!java.util.Objects.equals(expected, actual)) {
            throw new AssertionError("Expected " + expected + " but was " + actual);
        }
    }
    private static void check(String name, Runnable body) {
        body.run(); passed++; System.out.println("PASS: " + name);
    }
    private static void rejects(Runnable body) {
        try { body.run(); } catch (IllegalArgumentException expected) { return; }
        throw new AssertionError("Expected IllegalArgumentException");
    }
    public static void main(String[] args) {
        check("Continue takes precedence over a higher-confidence Start", () -> {
            var p = planner(new AtomicLong(), 3, 10, 0.85);
            var d = decide(p, "a", detection("start", 0.99), detection("continue", 0.81));
            equal(TAP, d.action); equal("Detected continue", d.reason); equal(30, d.x); equal(40, d.y);
        });
        check("Highest-confidence eligible control is selected", () -> {
            var p = planner(new AtomicLong(), 3, 10, 0.85);
            var d = decide(p, "a", new Detection("start", 0.8, 0, 0, 10, 10), detection("start", 0.95));
            equal(30, d.x);
        });
        check("An error blocks an otherwise eligible tap", () -> {
            var p = planner(new AtomicLong(), 3, 10, 0.85);
            var d = decide(p, "a", detection("error", 0.9), detection("continue", 0.99));
            equal(STOP_ERROR, d.action); equal(null, d.x); equal(null, d.y);
        });
        check("Recorded confidence is below the default 0.85 threshold", () -> {
            equal(0.85, VisualActionPlanner.DEFAULT_ERROR_THRESHOLD);
            equal(WAIT, decide(new VisualActionPlanner(3), "a", detection("error", 0.84808)).action);
        });
        check("An explicitly configured 0.84 threshold accepts the recorded confidence", () -> {
            var p = planner(new AtomicLong(), 3, 10, 0.84);
            equal(STOP_ERROR, decide(p, "a", detection("error", 0.84808)).action);
        });
        check("Threshold boundary is inclusive", () -> {
            var p = planner(new AtomicLong(), 3, 10, 0.85);
            equal(STOP_ERROR, decide(p, "a", detection("error", 0.85)).action);
        });
        check("An unchanged screen is not tapped twice", () -> {
            var p = planner(new AtomicLong(), 3, 10, 0.85);
            equal(TAP, decide(p, "a", detection("start", 0.9)).action);
            equal(WAIT, decide(p, "a", detection("start", 0.9)).action);
            equal(TAP, decide(p, "b", detection("continue", 0.9)).action);
        });
        check("No detections consume the observation budget", () -> {
            var p = planner(new AtomicLong(), 3, 2, 0.85);
            equal(WAIT, p.decide(EMPTY, "a", 100, 100).action);
            equal(WAIT, p.decide(EMPTY, "a", 100, 100).action);
            equal(STOP_OBSERVATION_LIMIT, p.decide(EMPTY, "a", 100, 100).action);
        });
        check("Unchanged-screen waits also consume the observation budget", () -> {
            var p = planner(new AtomicLong(), 3, 2, 0.85);
            equal(TAP, decide(p, "a", detection("start", 0.9)).action);
            equal(WAIT, decide(p, "a", detection("start", 0.9)).action);
            equal(STOP_OBSERVATION_LIMIT, decide(p, "a", detection("start", 0.9)).action);
        });
        check("Deadline stops waiting exactly at the configured duration", () -> {
            var clock = new AtomicLong(); var p = planner(clock, 3, 10, 0.85);
            clock.set(999_999_999); equal(WAIT, decide(p, "a").action);
            clock.set(1_000_000_000); equal(STOP_TIMEOUT, decide(p, "a").action);
        });
        check("A control detected after the deadline cannot trigger a tap", () -> {
            var clock = new AtomicLong(); var p = planner(clock, 3, 10, 0.85);
            clock.set(1_000_000_001);
            equal(STOP_TIMEOUT, decide(p, "a", detection("start", 0.99)).action);
        });
        check("Tap budget prevents additional actions on a changed screen", () -> {
            var p = planner(new AtomicLong(), 1, 10, 0.85);
            equal(TAP, decide(p, "a", detection("start", 0.9)).action);
            equal(STOP_RETRY_LIMIT, decide(p, "b", detection("continue", 0.9)).action);
        });
        check("A stopped sequence stays stopped", () -> {
            var p = planner(new AtomicLong(), 3, 10, 0.85);
            equal(STOP_ERROR, decide(p, "a", detection("error", 0.9)).action);
            equal(STOP_ERROR, decide(p, "b", detection("start", 0.99)).action);
        });
        check("Malformed boxes and non-finite confidence cannot produce taps", () -> {
            var p = planner(new AtomicLong(), 3, 10, 0.85);
            equal(WAIT, decide(p, "a", null, detection("start", Double.NaN),
                    detection("error", Double.POSITIVE_INFINITY), detection("start", 1.1),
                    new Detection("start", 0.9, -1, 0, 20, 20),
                    new Detection("start", 0.9, 0, 0, 101, 20),
                    new Detection("start", 0.9, 20, 0, 10, 20)).action);
        });
        check("Capture metadata is validated", () -> {
            var p = planner(new AtomicLong(), 3, 10, 0.85);
            rejects(() -> p.decide(null, "a", 100, 100));
            rejects(() -> p.decide(EMPTY, "", 100, 100));
            rejects(() -> p.decide(EMPTY, "a", 0, 100));
        });
        check("Invalid configuration is rejected", () -> {
            rejects(() -> planner(new AtomicLong(), 0, 10, 0.85));
            rejects(() -> planner(new AtomicLong(), 3, 0, 0.85));
            rejects(() -> planner(new AtomicLong(), 3, 10, Double.NaN));
            rejects(() -> new VisualActionPlanner(3, 10, Duration.ZERO, 0.85, 0.8, System::nanoTime));
        });
        System.out.println("Passed " + passed + " planner unit checks.");
    }
}
