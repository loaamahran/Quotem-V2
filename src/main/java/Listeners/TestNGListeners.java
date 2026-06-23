package Listeners;

import Drivers.UITest;
import Drivers.WebDriverProvider;
import Utils.FileUtils;
import Utils.dataReader.PropertyReader;
import Utils.logs.LogsManager;
import Utils.media.ScreenRecord;
import Utils.media.ScreenShotUtils;
import Utils.report.AllureAttachmentManager;
import Utils.report.AllureConstants;
import Utils.report.AllureEnvironmentManager;
import Utils.report.AllureReportGenerator;
import org.openqa.selenium.WebDriver;
import org.testng.*;
import org.testng.asserts.SoftAssert;
import validations.Validation;

import java.io.File;
import java.io.IOException;


public class TestNGListeners implements IInvokedMethodListener, ITestListener, IExecutionListener {

    // ── ADD THIS HELPER ────────────────────────────
    private boolean isUITest(ITestResult testResult) {
        boolean onClass = testResult.getInstance()
                .getClass()
                .isAnnotationPresent(UITest.class);
        boolean onMethod = false;
        try {
            onMethod = testResult.getInstance()
                    .getClass()
                    .getMethod(testResult.getName())
                    .isAnnotationPresent(UITest.class);
        } catch (NoSuchMethodException e) {
            LogsManager.info("Method not found: " + testResult.getName());
        }
        return onClass || onMethod;
    }

    // ── FIX beforeInvocation ───────────────────────
    public void beforeInvocation(IInvokedMethod method, ITestResult testResult) {
        if (method.isTestMethod()) {
            if (isUITest(testResult)) {  // ← was: instanceof UITest
                ScreenRecord.startRecording();
            }
            LogsManager.info("Test Case " + testResult.getName() + " started");
        }
    }

    // ── FIX afterInvocation ────────────────────────
    public void afterInvocation(IInvokedMethod method, ITestResult testResult) {
        WebDriver driver = null;
        if (method.isTestMethod()) {
            if (isUITest(testResult)) {  // ← was: instanceof UITest
                ScreenRecord.stopRecording(testResult.getName());
                if (testResult.getInstance() instanceof WebDriverProvider provider)
                    driver = provider.getWebDriver();
                switch (testResult.getStatus()) {
                    case ITestResult.SUCCESS -> {
                        try {
                            ScreenShotUtils.takePageScreenshot(driver, "passed-" + testResult.getName());
                        } catch (IOException e) {
                            LogsManager.error("Screenshot failed", e.getMessage());
                        }
                    }
                    case ITestResult.FAILURE -> {
                        try {
                            ScreenShotUtils.takePageScreenshot(driver, "failed-" + testResult.getName());
                        } catch (IOException e) {
                            LogsManager.error("Screenshot failed", e.getMessage());
                        }
                    }
                    case ITestResult.SKIP -> {
                        try {
                            ScreenShotUtils.takePageScreenshot(driver, "skipped-" + testResult.getName());
                        } catch (IOException e) {
                            LogsManager.error("Screenshot failed", e.getMessage());
                        }
                    }
                }
                AllureAttachmentManager.attachRecords(testResult.getName());
            }
            AllureAttachmentManager.attachLogs();
        }
    }

    // ── REST STAYS THE SAME ────────────────────────
    public void onExecutionStart() {
        // ✅ 1. Archive current log → saves previous run
        FileUtils.archiveFile(LogsManager.LOGS_PATH + "logs.log");

        // ✅ 2. Delete old archives → keeps folder clean
        FileUtils.deleteOldLogs(LogsManager.LOGS_PATH, 7);
        System.out.println("======= LISTENER STARTED =======");

        LogsManager.info("Test Execution started");
        cleanTestOutputDirectories();
        LogsManager.info("Directories cleaned");
        createTestOutputDirectories();
        LogsManager.info("Directories created");
        PropertyReader.loadProperties();
        LogsManager.info("Properties loaded");
        AllureEnvironmentManager.setEnvironmentVariables();
        LogsManager.info("Allure environment set");
    }

    public void onExecutionFinish() {
        System.out.println("======= LISTENER FINISHED =======");
        AllureReportGenerator.generateReports(false);
        AllureReportGenerator.openReport("");
        LogsManager.info("Test Execution Finished");
    }

    public void onTestSuccess(ITestResult result) {
        LogsManager.info("Test Case " + result.getName() + " passed");
    }

    public void onTestFailure(ITestResult result) {
        LogsManager.info("Test Case " + result.getName() + " failed");
    }

    public void onTestSkipped(ITestResult result) {
        LogsManager.info("Test Case " + result.getName() + " skipped");
    }

    private void cleanTestOutputDirectories() {
        FileUtils.cleanDirectory(AllureConstants.RESULTS_FOLDER.toFile());
        FileUtils.cleanDirectory(new File(ScreenShotUtils.SCREENSHOT_PATH));
        FileUtils.cleanDirectory(new File(ScreenRecord.RECORDINGS_PATH));
        FileUtils.cleanDirectory(new File("src/test/resources/downloads/"));

        // ✅ Archive old log — don't delete it
        //FileUtils.archiveFile(LogsManager.LOGS_PATH + "logs.log");
    }

    private void createTestOutputDirectories() {
        FileUtils.createDirectory(ScreenShotUtils.SCREENSHOT_PATH);
        FileUtils.createDirectory(ScreenRecord.RECORDINGS_PATH);
        FileUtils.createDirectory("src/test/resources/downloads/");
      //  FileUtils.createDirectory(AllureConstants.RESULTS_FOLDER.toString());
    }
}
