package com.depi.asserts;

import org.testng.asserts.IAssert;
import org.testng.asserts.SoftAssert;

/** Soft assert (collects failures, reports at assertAll) that logs Expected vs Actual for every check. */
public class LoggingSoftAssert extends SoftAssert {
    @Override
    public void onAssertSuccess(IAssert<?> a) { AssertLogger.log(a, true); }

    @Override
    public void onAssertFailure(IAssert<?> a, AssertionError ex) { AssertLogger.log(a, false); }
}
