package com.depi.asserts;

import io.qameta.allure.Allure;
import io.qameta.allure.model.Status;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.asserts.IAssert;

/** Prints every check to the console as: test | message | Expected | Actual | PASS/FAIL
 *  and adds the same line as a step in the Allure report. */
final class AssertLogger {
    private static final String GREEN = "\u001B[32m", RED = "\u001B[31m", RESET = "\u001B[0m";

    private AssertLogger() { }

    static void log(IAssert<?> a, boolean passed) {
        ITestResult r = Reporter.getCurrentTestResult();
        String test = r == null ? "" : r.getMethod().getMethodName();
        String label = a.getMessage() == null ? "Check" : a.getMessage();
        String expected = a.getExpected() == null ? "true" : String.valueOf(a.getExpected());
        String actual = String.valueOf(a.getActual());
        String status = passed ? "PASS" : "FAIL";

        String line = String.format("[%s] %s | Expected: %s | Actual: %s | %s",
                test, label, expected, actual, status);
        (passed ? System.out : System.err).println((passed ? GREEN : RED) + line + RESET);

        Allure.step(String.format("%s → Expected: %s | Actual: %s", label, expected, actual),
                passed ? Status.PASSED : Status.FAILED);
    }
}
