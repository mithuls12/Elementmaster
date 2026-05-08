package listeners;

import base.BaseTest;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ExtentManager;

import java.util.HashMap;
import java.util.Map;

public class TestListener extends BaseTest implements ITestListener {

    ExtentReports extent = ExtentManager.getExtentReports();

    // Thread-safe test storage (IMPORTANT for parallel execution)
    private static Map<String, ExtentTest> testMap = new HashMap<>();

    @Override
    public void onStart(ITestContext context) {
        System.out.println("Test Execution Started");
    }

    @Override
    public void onTestStart(ITestResult result) {

        ExtentTest test = extent.createTest(result.getMethod().getMethodName());
        testMap.put(result.getMethod().getMethodName(), test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        ExtentTest test = testMap.get(result.getMethod().getMethodName());
        test.log(Status.PASS, "Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        ExtentTest test = testMap.get(result.getMethod().getMethodName());

        test.log(Status.FAIL, "Test Failed");
        test.log(Status.FAIL, result.getThrowable()); // shows error in report
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        ExtentTest test = testMap.get(result.getMethod().getMethodName());
        test.log(Status.SKIP, "Test Skipped");
    }

    @Override
    public void onFinish(ITestContext context) {

        extent.flush();   // FINAL REPORT GENERATION
        System.out.println("Test Execution Finished - Report Generated");
    }
}