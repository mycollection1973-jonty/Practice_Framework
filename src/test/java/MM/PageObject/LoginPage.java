package MM.PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends PageFactor{
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(name="data[User][username]")
	@CacheLookup
	public WebElement username;
	
	@FindBy(name="data[User][password]")
	@CacheLookup
	public WebElement password;
	
	@FindBy(xpath="//button[@type='submit']//span")
	@CacheLookup
	public WebElement Login;

}
