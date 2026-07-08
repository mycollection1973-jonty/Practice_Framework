package MM.PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountPage extends PageFactor {

	WebDriver driver;
	
	public AccountPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//a[@class='navbar-brand']/small")
	public WebElement accLogo;
	
	@FindBy(id="DetailName")
	public WebElement bbName;
	
	@FindBy(xpath="//li[@class='green']//i[@class='ace-icon fa fa-caret-down']")
	public WebElement drop;
	
	@FindBy(xpath="//i[@class='ace-icon fa fa-power-off']")
	public WebElement logout;
	
	public String logo()
	{
		return accLogo.getText();
	}
	
	public String bloodName()
	{
		String bbn = bbName.getAttribute("value");
		return bbn;
	}
	
	public void logdrop()
	{
		drop.click();
	}
	public void lgout()
	{
		logout.click();
	}
}
