package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends Basepage
{
		//constructor
	
	public HomePage(WebDriver driver)
	{
	  super(driver);
	}
	
		//locators
		
	@FindBy(xpath = "//span[normalize-space()='My Account']")
	WebElement lnkMyAccount;
	
	@FindBy(xpath = "//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Register']")
	WebElement lnkRegister;
	@FindBy(xpath = "//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Login']")
	WebElement lnkLogin;
	
		//test methods
	
	public void clkMyaccount()
	{
		lnkMyAccount.click();
	}
	
	public void clkRegister()
	{
		lnkRegister.click();
	}
	public void clikLogin()
	{
		lnkLogin.click();
	}
}
