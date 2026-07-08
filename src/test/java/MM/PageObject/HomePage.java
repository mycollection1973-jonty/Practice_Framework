package MM.PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends PageFactor {
	
	WebDriver driver;
	
	public HomePage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//a[text()='Join Us']")
	public WebElement joinBtn;
	
	@FindBy(xpath="//a[text()='Login']")
	public WebElement loginBtn;
	
	@FindBy(xpath="//a[@class='navbar-brand']/small")
	public WebElement logo;
	
	public void joinButton()
	{
		joinBtn.click();
	}
	
	public void loginButton()
	{
		loginBtn.click();
	}
	
	public void headerLogo()
	{
		logo.click();
	}

}
