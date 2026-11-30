package com.depi.listeners;

import com.depi.utils.DriverFactory;
import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.ByteArrayInputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

/** Attaches a screenshot to Allure and saves it as TC-ID_Status.png (like docs/sample-run). */
public class TestListener implements ITestListener {

    @Override public void onTestSuccess(ITestResult r) { capture(r, "Passed"); }
    @Override public void onTestFailure(ITestResult r) { capture(r, "Failed"); }
    @Override public void onTestSkipped(ITestResult r) { capture(r, "Skipped"); }

    private void capture(ITestResult result, String status) {
        WebDriver driver = DriverFactory.getDriver();
        if (driver == null) return;
        try {
            byte[] png = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            String name = tcId(result) + "_" + status;
            Allure.addAttachment(name, "image/png", new ByteArrayInputStream(png), ".png");
            Path dir = Path.of("screenshots");
            Files.createDirectories(dir);
            Files.write(dir.resolve(name + ".png"), png);
        } catch (Exception e) {
            System.err.println("Screenshot failed: " + e.getMessage());
        }
    }

    /** Uses the tcId from the data row when present, else the method name. */
    private String tcId(ITestResult r) {
        Object[] p = r.getParameters();
        if (p.length > 0 && p[0] instanceof Map<?, ?> m && m.get("tcId") != null) return m.get("tcId").toString();
        return r.getMethod().getMethodName();
    }
}
