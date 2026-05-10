package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.AccountRegistration;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass
{

	@Test(groups={"Regression","Master"})
	public void verify_account_register()
	{
		logger.info("******Starting TC001_AccountRegistrationTest******** ");
		
		try 
		{
		HomePage hp = new HomePage(driver);
		hp.clkMyaccount();
		logger.info("====Clicked on My Account Link====");
		hp.clkRegister();
		logger.info("====Clicked on Register link====");
		
		AccountRegistration ar = new AccountRegistration(driver);
		logger.info("====Providing user details====");
		
		ar.firstName(randomString());
		ar.lastName(randomString());
		ar.email(randomString()+"@gmail.com");
		ar.telephone(randomString());
		
		ar.password("abcdef!");
		ar.confirmpassword("abcdef!");
		
		ar.privacypolicy();
		ar.btncontinue();
		
		logger.info("====Validating Expected message====");
		String confmessage =ar.confirmationMessage();
		
		  if(confmessage.equals("Your Account Has Been Created!")) 
		  {
			  Assert.assertTrue(true); 
		  }
		  else 
		  {
			  logger.error("=====Test Failed====");
			  logger.debug("====Debug logs===");
			  Assert.assertTrue(false);
		  }
		 
		//Assert.assertEquals(confmessage, "Your Account Has Been Created!");
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		
		logger.info("*******Finished TC001_AccountRegistrationTest******** ");
	}
	
	
}
