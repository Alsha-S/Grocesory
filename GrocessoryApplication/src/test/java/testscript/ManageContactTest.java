package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constants.Constant;
import mainproject.Baseclass;
import pages.HomePage;
import pages.LoginPage;
import pages.ManageContactPage;
import utility.ExcelUtility;
import utility.RandomDataUtility;

public class ManageContactTest extends Baseclass{
	HomePage home;
	ManageContactPage manage;


	
	@Test(description="user is trying to update contact info")
	public void verifyWhetheruserisabletoupdateContactInfo() throws IOException {
		String usernamevalue=ExcelUtility.getStringData(1, 0, "grologin");
		String passwordvalue=ExcelUtility.getStringData(1, 1, "grologin");
		LoginPage login=new LoginPage(driver);
		login.enterusername(usernamevalue).enterpassword(passwordvalue);
		home=login.dologin();
	manage=home.clickmanagecontactinfo();		
			manage.clickActionOption();
			
			
		String mailidvalue=ExcelUtility.getStringData(1, 0, "ManageContactPage");
		RandomDataUtility data=new RandomDataUtility();
		String phonenumbervalue=data.randomPhoneNumber();
			manage.clearPhonenumber().updatephonenumber(phonenumbervalue).clearmailid().updatermailid(mailidvalue).clickUpdateoption();
			boolean alertdisplay=manage.getdisplay();
Assert.assertTrue(alertdisplay, Constant.ERRORINCONTACTUPDATE);			
}
}
