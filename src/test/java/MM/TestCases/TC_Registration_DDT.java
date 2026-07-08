package MM.TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import MM.PageObject.AccountPage;
import MM.PageObject.ActionEle;
import MM.PageObject.EntryPage;
import MM.PageObject.HomePage;
import MM.PageObject.JoinRegisterPage;
import MM.Utilities.DataProviders;


public class TC_Registration_DDT extends BaseClass {
	
	@Test(dataProvider="RegisterData", dataProviderClass=DataProviders.class)
	public void account_reg(String email, String BName, String UName, String pass, String cnpass) throws InterruptedException
	{
		EntryPage ep = new EntryPage(driver);
		HomePage hp = new HomePage(driver);
		JoinRegisterPage jrp = new JoinRegisterPage(driver);
		AccountPage ap = new AccountPage(driver);
		ActionEle ae = new ActionEle(driver);
		
//		String usrname = randomString()+randomNumber();
//		String name = randomString();
//		String email = randomString() + "yahoo.com";
//		String pswd = randomString()+randomNumber();
		
		ae.Buttonpress(ep.homeBtn);//ep.clickHome();
		ae.Buttonpress(hp.joinBtn);//hp.joinButton();
		ae.Buttonpress(jrp.DropDwn);//jrp.drop();
		ae.Buttonpress(jrp.dropOptions.get(1));//jrp.options();
		ae.enterText(jrp.Name, BName);//jrp.name(BName);
		ae.enterText(jrp.UName, UName);//jrp.username(UName);
		ae.enterText(jrp.Email, email);//jrp.email(email);
		ae.enterText(jrp.password, pass);//jrp.pass(pass);
		ae.enterText(jrp.cnfpassword, cnpass);//jrp.cnfpass(cnpass);
		ae.Buttonpress(jrp.checkbox);//jrp.check();
		ae.Buttonpress(jrp.register);//jrp.reg();
		ae.Buttonpress(ap.drop);//ap.logdrop();
		ae.Buttonpress(ap.logout);//ap.lgout();
		ae.Buttonpress(hp.logo);//hp.headerLogo();
		
	//	System.out.println(usrname+"\t"+name+"\t"+email+"\t"+pswd);
		System.out.println(ap.bloodName());
		Assert.assertEquals(ap.bloodName().toLowerCase(), BName.toLowerCase());
		Assert.assertTrue(ap.logo().toLowerCase().contains(BName.toLowerCase()));
		
	}

}
