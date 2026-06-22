package utils;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import org.junit.jupiter.api.extension.BeforeEachCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;

import java.util.Optional;


public class TestReportExtension implements BeforeEachCallback, TestWatcher {

    @Override
    public void beforeEach(ExtensionContext context) {
        ReportManager.createTest(context.getDisplayName());
    }

    @Override
    public void testSuccessful(ExtensionContext context) {
        ExtentTest test = ReportManager.getCurrentTest();
        if (test != null) {
            test.pass("Test je uspesno prosao.");
        }
    }

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        ExtentTest test = ReportManager.getCurrentTest();
        if (test == null) {
            return;
        }
        test.fail(cause);

        String screenshotPath = ScreenshotUtil.capture(DriverFactory.getDriver(), context.getDisplayName());
        if (screenshotPath != null) {
            try {
                test.fail("Screenshot u trenutku pada testa:",
                        MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
            } catch (Exception e) {
                test.warning("Screenshot sacuvan na: " + screenshotPath);
            }
        }
    }

    @Override
    public void testAborted(ExtensionContext context, Throwable cause) {
        ExtentTest test = ReportManager.getCurrentTest();
        if (test != null) {
            test.skip("Test prekinut: " + cause);
        }
    }

    @Override
    public void testDisabled(ExtensionContext context, Optional<String> reason) {
        ExtentTest test = ReportManager.getCurrentTest();
        if (test != null) {
            test.skip("Test iskljucen: " + reason.orElse("bez razloga"));
        }
    }

}
