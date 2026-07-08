package MM.TestCases;

import org.testng.annotations.Test;

import MM.PageObject.AccountPage;
import MM.PageObject.ActionEle;
import MM.PageObject.EntryPage;
import MM.PageObject.HomePage;
import MM.PageObject.LoginPage;

public class TC_Login extends BaseClass {
	
	@Test
	public void acc_login()
	{
		EntryPage ep = new EntryPage(driver);
		HomePage hp = new HomePage(driver);
		AccountPage ap = new AccountPage(driver);
		LoginPage lp = new LoginPage(driver);
		ActionEle ae = new ActionEle(driver);
		
		ae.Buttonpress(ep.homeBtn);
		ae.Buttonpress(hp.loginBtn);
		ae.enterText(lp.username, "x1u13vo0z6");
		ae.enterText(lp.password, "2kgyrsikva");
		ae.Buttonpress(lp.Login);
		
		System.out.println(ae.TextEle(ap.accLogo));
	}

}
