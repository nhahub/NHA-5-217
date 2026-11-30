package com.depi.asserts;

import org.testng.asserts.Assertion;
import org.testng.asserts.IAssert;

/** Hard assert (stops the test on failure) that logs Expected vs Actual for every check. */
public class LoggingAssert extends Assertion {
    @Override
    public void onAssertSuccess(IAssert<?> a) { AssertLogger.log(a, true); }

    @Override
    public void onAssertFailure(IAssert<?> a, AssertionError ex) { AssertLogger.log(a, false); }
}
