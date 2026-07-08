package MM.TestCases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import MM.PageObject.AccountPage;
import MM.PageObject.EntryPage;
import MM.PageObject.HomePage;
import MM.PageObject.JoinRegisterPage;

public class TC_Registration extends BaseClass {

	@Test
	public void account_reg()
	{
		EntryPage ep = new EntryPage(driver);
		HomePage hp = new HomePage(driver);
		JoinRegisterPage jrp = new JoinRegisterPage(driver);
		AccountPage ap = new AccountPage(driver);
		
		String usrname = randomString()+randomNumber();
		String name = randomString();
		String email = randomString() + "yahoo.com";
		String pswd = randomString()+randomNumber();
		ep.clickHome();
		hp.joinButton();
		jrp.drop();
		jrp.options();
		jrp.name(name);
		jrp.username(usrname);
		jrp.email(email);
		jrp.pass(pswd);
		jrp.cnfpass(pswd);
		jrp.check();
		jrp.reg();
		
		System.out.println(usrname+"\t"+name+"\t"+email+"\t"+pswd);
		System.out.println(ap.bloodName());
		Assert.assertEquals(ap.bloodName().toLowerCase(), name.toLowerCase());
		Assert.assertTrue(ap.logo().toLowerCase().contains(name.toLowerCase()));
		
	}
	
}
