package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_Verify_Login extends BaseClass
{
	@Test(groups={"Sanity","Master"})
	public void verify_Login()
	{
		logger.info("*******Started TC002_Verify_Login *********");
		try {
		HomePage hp = new HomePage(driver);
		hp.clkMyaccount();
		hp.clikLogin();
		
		LoginPage lp =new LoginPage(driver);
		lp.setEmail(p.getProperty("email"));
		lp.setPassword(p.getProperty("password"));
		lp.clkLogin();
		
		MyAccountPage map = new MyAccountPage(driver);
		boolean targetpage= map.isMessageDisplay();
		Assert.assertTrue(targetpage);
		}
		catch (Exception e) {
			Assert.fail();
		}
		
		logger.info("*******Fineshed TC002_Verify_Login *********");
	}
}
