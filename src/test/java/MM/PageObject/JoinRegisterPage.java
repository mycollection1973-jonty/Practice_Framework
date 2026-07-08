package MM.PageObject;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class JoinRegisterPage extends PageFactor {

	WebDriver driver;
	
	public JoinRegisterPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//button[@data-id='UserRole']")
	public WebElement DropDwn;
	
	@FindBy(xpath="//ul[@role='menu']//a")
	public List<WebElement> dropOptions;
	
	@FindBy(xpath="//input[@name='data[Detail][Name]']")
	public WebElement Name;
	
	@FindBy(xpath="//input[@name='data[User][username]']")
	public WebElement UName;
	
	@FindBy(xpath="//input[@name='data[User][Email]']")
	public WebElement Email;
	
	@FindBy(xpath="//input[@name='data[User][password]']")
	public WebElement password;
	
	@FindBy(xpath="//input[@name='data[User][password1]']")
	public WebElement cnfpassword;
	
	@FindBy(xpath="//input[@type='checkbox']")
	public WebElement checkbox;
	
	@FindBy(xpath="//button[@type='submit']/span")
	public WebElement register;
	
	public void drop()
	{
		DropDwn.click();
	}
	
	public void options()
	{
		dropOptions.get(1).click();
	}
	
	public void name(String nam) 
	{
		Name.sendKeys(nam);
	}
	
	public void username(String unam)
	{
		UName.sendKeys(unam);
	}
	public void email(String mail)
	{
		Email.sendKeys(mail);
	}
	public void pass(String pwd)
	{
		password.sendKeys(pwd);
	}
	public void cnfpass(String cpwd)
	{
		cnfpassword.sendKeys(cpwd);
	}
	public void check()
	{
		checkbox.click();
	}
	
	public void reg()
	{
		register.click();
	}
	
}
