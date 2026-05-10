package utilities;
import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.*;
import org.testng.ITestContext;
	
import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtentReportManager {

 private static ExtentReports extent;
 private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

	    // Initialize Report (Fetch OS & Browser from testng.xml)
 	public static ExtentReports initReport(ITestContext context) {
	        if (extent == null) {

	     // Get parameters from XML
	      String os = context.getCurrentXmlTest().getParameter("os");
	      String browser = context.getCurrentXmlTest().getParameter("browser");

	      String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
	            String path = System.getProperty("user.dir") + "/reports/Extent_" + timestamp + ".html";

	            ExtentSparkReporter reporter = new ExtentSparkReporter(path);
	            reporter.config().setReportName("Automation Report");
	            reporter.config().setDocumentTitle("Execution Results");

	            extent = new ExtentReports();
	            extent.attachReporter(reporter);

	            // Add System Info
	            extent.setSystemInfo("OS", os);
	            extent.setSystemInfo("Browser", browser);
	            extent.setSystemInfo("Execution Time", timestamp);
	        }
	        return extent;
	    }

	    // Create Test + Groups
	    public static void createTest(String testName, String[] groups) {
	        ExtentTest extentTest = extent.createTest(testName);

	        if (groups != null && groups.length > 0) {
	            extentTest.assignCategory(groups);
	        }

	        test.set(extentTest);
	    }

	    // Logging
	    public static void pass(String msg) {
	        test.get().pass(msg);
	    }

	    public static void fail(String msg) {
	        test.get().fail(msg);
	    }

	    public static void skip(String msg) {
	        test.get().skip(msg);
	    }

	    // Screenshot on Failure
	    public static void attachScreenshot(WebDriver driver, String testName) {
	        try {
	            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
	            String path = System.getProperty("user.dir") + "/screenshots/" + testName + "_" + timestamp + ".png";

	            TakesScreenshot ts = (TakesScreenshot) driver;
	            java.io.File src = ts.getScreenshotAs(OutputType.FILE);
	            java.nio.file.Files.copy(src.toPath(), new java.io.File(path).toPath());

	            test.get().addScreenCaptureFromPath(path);

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    // Flush Report
	    public static void flushReport() {
	        extent.flush();
	    }
	}
