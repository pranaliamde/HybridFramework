package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass
{
	@Test(dataProvider = "LoginData",dataProviderClass = DataProviders.class, groups="DDT")//getting data provider from different class
	public void verify_LoginDDT(String email,String pwd, String exp) 
	{
		logger.info("*********Starting TC003_LoginDDT*******************" );
		
		try {
		HomePage hp = new HomePage(driver);
		hp.clkMyaccount();
		hp.clikLogin();
	
		LoginPage lp =new LoginPage(driver);
		lp.setEmail(email);
		lp.setPassword(pwd);
		lp.clkLogin();
	
		MyAccountPage map = new MyAccountPage(driver);
		boolean targetpage= map.isMessageDisplay();
		
		/*Data valid - login success- test pass - logout
		Data valid - login failed - test fail

		Data Invalid - Login success - Test fail- logout
		Data Invalid - login failed - Test pass*/
	
		if(exp.equalsIgnoreCase("Valid"))
		{
			if(targetpage==true) 
			{
				map.clkLogout();
				Assert.assertTrue(true);
			}
			else
			{
				Assert.assertTrue(false);
			}
		}
		
		if(exp.equalsIgnoreCase("Invalid"))
		{
			if(targetpage==true) 
			{
				map.clkLogout();
				Assert.assertTrue(false);
			}
			else
			{
				Assert.assertTrue(true);
			}
		}
		} catch (Exception e) {
			Assert.fail();
		}
		
		logger.info("*********Finished TC003_LoginDDT*******************");
	}
}
