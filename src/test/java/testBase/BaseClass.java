package testBase;

import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import utilities.ExtentReportManager;

public class BaseClass 
{
	public static WebDriver driver;
	public Logger logger;//log4j2
	public Properties p;
	
	@BeforeClass(groups={"Sanity","Regression","Master","DDT"})
	@Parameters({"os","browser"})
	public void setup(String os,String br) throws IOException
	{
		//loading config.properties file
		FileReader file = new FileReader("./src//test//resources//config.properties");
		p= new Properties();
		p.load(file);
		
		logger=LogManager.getLogger(this.getClass());//log4j2
		
		
		if(p.getProperty("environment").equalsIgnoreCase("remote")) 
		{
			DesiredCapabilities capabilities = new DesiredCapabilities();
			//capabilities.setPlatform(Platform.WIN11); not defining here coz we are taking this inputs from XML file.
			
			//os
			if(os.equalsIgnoreCase("windows"))
			{
				capabilities.setPlatform(Platform.WIN11);
			}
			else if (os.equalsIgnoreCase("mac"))
			{
				capabilities.setPlatform(Platform.MAC);
			}
			else {
				System.out.println("No Matching OS");
				return;
			}
			
			//browser
			switch (br.toLowerCase()) {
			case "chrome":capabilities.setBrowserName("chrome");break;
			case "edge": capabilities.setBrowserName("edge");break;
			case "firefox":capabilities.setBrowserName("firefox");break;
			default:System.out.println("No matching browser");break;
			}
			
			driver= new RemoteWebDriver(new URL("http://192.168.1.118:4444/wd/hub"),capabilities);
		}
		
		if(p.getProperty("environment").equalsIgnoreCase("local")) 
		{
			switch (br.toLowerCase()) 
			{
			case "chrome": driver=new ChromeDriver();break;
			case "edge": driver = new EdgeDriver();break;
			case "firefox": driver= new FirefoxDriver();break;
			default:
				System.out.println("Invalid Browser..");
				return;
			}
		}
		
		
		
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		driver.get(p.getProperty("appUrl"));// reading URL from properties file.
		driver.manage().window().maximize();
	}
	
	public String randomString()
	{
		String generatedString= RandomStringUtils.randomAlphabetic(5);
		return generatedString;
	}
	
	@AfterClass(groups={"Sanity","Regression","Master","DDT"})
	public void tearDown()
	{
		driver.close();
	}
}
