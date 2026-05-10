package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends Basepage
{

	public MyAccountPage(WebDriver driver) 
	{
		super(driver);
	}
	
	@FindBy(xpath = "//h2[normalize-space()='My Account']")
	WebElement msgHeading;
	
	@FindBy(xpath = "//a[@class='list-group-item'][normalize-space()='Logout']")
	WebElement lnkLogout;
	
	public boolean isMessageDisplay()
	{
		try {
			boolean msgVisiblity = msgHeading.isDisplayed();
			return msgVisiblity;
		}
		catch (Exception e) {
			return false;
		}
	}

	public void clkLogout()
	{
		lnkLogout.click();
	}
}
