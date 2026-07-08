package MM.PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import MM.TestCases.BaseClass;

public class ActionEle extends PageFactor {
	
	WebDriver driver;
	
	public ActionEle(WebDriver driver)
	{
		super(driver);
	}

	public void enterText(WebElement ele, String value)
	{
		ele.sendKeys(value);
	}
	
	public void Buttonpress(WebElement ele)
	{
		ele.click();
	}
	
	public String TextEle(WebElement ele)
	{
		 return ele.getText();
	}
}
