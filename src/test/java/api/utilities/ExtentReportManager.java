package api.utilities;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager implements ITestListener {

    public static ExtentReports extent;
    public static ExtentTest test;

    // Report Setup Method
    public static ExtentReports getReportInstance() {

        if (extent == null) {

            // Unique timestamp for report name
            String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());

            // Report location
            String reportPath = System.getProperty("user.dir") + "/reports/APITest-Report-" + timeStamp + ".html";

            // Spark Reporter
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);

            // Configurations
            sparkReporter.config().setDocumentTitle("PetStore API Automation Report");
            sparkReporter.config().setReportName("Rest Assured Data Driven Testing");
            sparkReporter.config().setTheme(Theme.DARK);
            sparkReporter.config().setTimeStampFormat("EEEE, MMMM dd, yyyy, hh:mm a '('zzz')'");

            // Main Extent Report
            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);

            // System Information
            extent.setSystemInfo("Application", "Pet Store Users API");
            extent.setSystemInfo("Operating System", System.getProperty("os.name"));
            extent.setSystemInfo("User Name", System.getProperty("user.name"));
            extent.setSystemInfo("Java Version", System.getProperty("java.version"));
            extent.setSystemInfo("Project Name", "PetStoreAutomation");
            extent.setSystemInfo("Module", "User API");
            extent.setSystemInfo("Tester", "Jyothi");
            extent.setSystemInfo("Environment", "QA");
        }

        return extent;
    }

    // =========================
    // ITestListener Methods
    // =========================

    @Override
    public void onStart(ITestContext context) {
        getReportInstance();
        System.out.println("Execution Started...");
    }

    @Override
    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.pass("Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.fail("Test Failed");
        test.fail(result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.skip("Test Skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
        System.out.println("Execution Completed...");
    }
}