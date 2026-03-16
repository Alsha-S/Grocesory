package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constants.Constant;
import mainproject.Baseclass;
import pages.AdminPage;
import pages.HomePage;
import pages.LoginPage;
import utility.ExcelUtility;
import utility.RandomDataUtility;

public class AdminTest extends Baseclass{
	HomePage home;
	AdminPage admin;


	@Test
	public void verifyWhetherUserIsAbleToGoAdminUser() throws IOException {
		String usernamevalue=ExcelUtility.getStringData(1, 0, "grologin");
		String passwordvalue=ExcelUtility.getStringData(1, 1, "grologin");
				LoginPage login=new LoginPage(driver);
				login.enterusername(usernamevalue).enterpassword(passwordvalue);
				home=login.dologin();
				admin=home.clickmoreinfo();
				RandomDataUtility data=new RandomDataUtility();
				String adminuser=data.randomUsername();//using faker class
				String adminpass=data.randompasword();
			 admin.clicknew().enteradminusername(adminuser).enteradminpassword(adminpass).dropdown().savebutton();
			 boolean alertt=admin.alert();
				Assert.assertTrue(alertt, Constant.ERRORINADDNEWUSER);
				
			 
				 }

	@Test
	public void searchWhetherTheUserIsPresentOrNot() throws IOException {
			String usernamevalue=ExcelUtility.getStringData(1, 0, "grologin");
			String passwordvalue=ExcelUtility.getStringData(1, 1, "grologin");
					LoginPage login=new LoginPage(driver);
					login.enterusername(usernamevalue).enterpassword(passwordvalue).dologin();
					admin=home.clickmoreinfo();
					String adminuser=ExcelUtility.getStringData(1, 0, "adminlogin");
					 admin.searchbutton().searchName(adminuser).searchType().finishSearch();
					 boolean searchdisplay=admin.usersearch();
					 Assert.assertTrue(searchdisplay, Constant.SEARCHERROR);
				}
}