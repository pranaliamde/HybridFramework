package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AccountRegistration extends Basepage
{
	WebDriver driver;
	//constructor
	public AccountRegistration(WebDriver driver)
	{
		super(driver);
	}
	
	//locators
	
	@FindBy(xpath = "//input[@id='input-firstname']")
	WebElement txtFirstName;
	
	@FindBy(xpath = "//input[@id='input-lastname']")
	WebElement txtLastName;
	
	@FindBy(xpath="//input[@id='input-email']")
	WebElement txtEmail;
	
	@FindBy(xpath="//input[@id='input-telephone']")
			WebElement txtTelephone;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement txtPassword;
	
	@FindBy(xpath="//input[@id='input-confirm']")
			WebElement txtConfirmPassword;
	
	@FindBy(xpath="//input[@name='agree']")
	WebElement chkPrivacyPolicy;
	
	@FindBy(xpath="//input[@value='Continue']")
	WebElement btContinue;
	
	@FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement confirmmsg;
	
	//test methods
	
	public void firstName(String fname)
	{
		txtFirstName.sendKeys(fname);
	}
	
	public void lastName(String lname)
	{
		txtLastName.sendKeys(lname);
	}
	public void email(String email)
	{
		txtEmail.sendKeys(email);
	}
	public void telephone(String telephone)
	{
		txtTelephone.sendKeys(telephone);
	}
	
	public void password(String password)
	{
		txtPassword.sendKeys(password);
	}
	
	public void confirmpassword(String cpassword)
	{
		txtConfirmPassword.sendKeys(cpassword);
	}
	public void privacypolicy()
	{
		chkPrivacyPolicy.click();
	}
	public void btncontinue()
	{
		btContinue.click();
	}
	

	
	public String confirmationMessage()
	{
		try {
			return confirmmsg.getText();
		} catch (Exception e) {
			return e.getMessage();
		}
		
		
	}
}
