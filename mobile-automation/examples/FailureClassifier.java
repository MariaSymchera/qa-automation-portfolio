package portfolio.mobile;

/** Categories describe observations, not a verified root cause. */
public final class FailureClassifier {
    public enum Category {
        APP_ERROR_OBSERVED, SESSION_UNAVAILABLE, EXPECTED_STATE_TIMEOUT,
        ASSERTION_FAILED, UNCLASSIFIED
    }
    public static Category classify(boolean appErrorObserved, boolean sessionAvailable,
                                    boolean expectedStateTimedOut, boolean assertionFailed) {
        if (appErrorObserved) return Category.APP_ERROR_OBSERVED;
        if (!sessionAvailable) return Category.SESSION_UNAVAILABLE;
        if (expectedStateTimedOut) return Category.EXPECTED_STATE_TIMEOUT;
        if (assertionFailed) return Category.ASSERTION_FAILED;
        return Category.UNCLASSIFIED;
    }
    private FailureClassifier() { }
}
