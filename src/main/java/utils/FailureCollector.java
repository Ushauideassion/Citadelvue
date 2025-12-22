package utils;

import java.util.ArrayList;
import java.util.List;

public class FailureCollector {

    public static class Failure {
        public String company;
        public String step;
        public String screenshot;

        public Failure(String company, String step, String screenshot) {
            this.company = company;
            this.step = step;
            this.screenshot = screenshot;
        }
    }

    private static final List<Failure> failures = new ArrayList<>();

    public static void addFailure(String company, String step, String screenshot) {
        failures.add(new Failure(company, step, screenshot));
    }

    public static List<Failure> getFailures() {
        return failures;
    }

    public static boolean hasFailures() {
        return !failures.isEmpty();
    }
}
