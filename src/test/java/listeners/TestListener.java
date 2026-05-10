package listeners;
	import org.openqa.selenium.WebDriver;
	import org.testng.*;
	import utilities.ExtentReportManager;

	public class TestListener implements ITestListener {

	    @Override
	    public void onStart(ITestContext context) {
	        ExtentReportManager.initReport(context);
	    }

	    @Override
	    public void onTestStart(ITestResult result) {
	        ExtentReportManager.createTest(
	                result.getMethod().getMethodName(),
	                result.getMethod().getGroups()
	        );
	    }

	    @Override
	    public void onTestSuccess(ITestResult result) {
	        ExtentReportManager.pass("Test Passed");
	    }

	    @Override
	    public void onTestFailure(ITestResult result) {
	        ExtentReportManager.fail(result.getThrowable().toString());

	        try {
	            Object testClass = result.getInstance();
	            WebDriver driver = (WebDriver) testClass.getClass()
	                    .getField("driver")
	                    .get(testClass);

	            ExtentReportManager.attachScreenshot(
	                    driver,
	                    result.getMethod().getMethodName()
	            );

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    @Override
	    public void onTestSkipped(ITestResult result) {
	        ExtentReportManager.skip("Test Skipped");
	    }

	    @Override
	    public void onFinish(ITestContext context) {
	        ExtentReportManager.flushReport();
	    }
	}


