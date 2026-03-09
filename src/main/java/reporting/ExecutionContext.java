package reporting;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class ExecutionContext {

    private static final List<FailureContext> failures =
            new CopyOnWriteArrayList<>();

    public static void addFailure(FailureContext failure) {
        failures.add(failure);
    }

    public static List<FailureContext> getFailures() {
        return failures;
    }

    public static void clear() {
        failures.clear();
    }
}