package MM.PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class EntryPage extends PageFactor {
	
	WebDriver driver;
	
	public EntryPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//a[text()='Home']")
	public WebElement homeBtn;
	
	public void clickHome()
	{
		homeBtn.click();
	}

}
