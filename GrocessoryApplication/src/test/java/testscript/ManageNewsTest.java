package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constants.Constant;
import mainproject.Baseclass;
import pages.HomePage;
import pages.LoginPage;
import pages.ManageNewsPage;
import utility.ExcelUtility;

public class ManageNewsTest extends Baseclass{
	HomePage home;
	ManageNewsPage manage;


	@Test(description="user is trying to add new news")
	public void verifyWhetheruserisabletoAddNewNews() throws IOException {
		String usernamevalue=ExcelUtility.getStringData(1, 0, "grologin");
		String passwordvalue=ExcelUtility.getStringData(1, 1, "grologin");
	LoginPage login=new LoginPage(driver);
	login.enterusername(usernamevalue).enterpassword(passwordvalue);
	home=login.dologin();
	
manage=home.clickManageNewsMoreInfo();

			String newstitles=ExcelUtility.getStringData(1, 0, "newnews");
			manage.clickNew().enterNewNews(newstitles).clickSave();
			
			boolean display=manage.getdisplay();
			Assert.assertTrue(display, Constant.ERRORINADDNEWNEWS);
			
			
	}
	@Test(description="user is trying to search added new news")
	public void verifyWhetheruserisabletoFindAddedNews() throws IOException {
		String usernamevalue=ExcelUtility.getStringData(1, 0, "grologin");
		String passwordvalue=ExcelUtility.getStringData(1, 1, "grologin");
	LoginPage login=new LoginPage(driver);
	login.enterusername(usernamevalue).enterpassword(passwordvalue);
   home=login.dologin();

			manage=home.clickManageNewsMoreInfo();

			String newstitles=ExcelUtility.getStringData(1, 0, "newnews");			
			manage.clickSearch().searchNews(newstitles).click();
			
			boolean correctnews= manage.getTextdisplay();
			Assert.assertTrue(correctnews,Constant.ERRORINSEARCHNEWS);
	}
}	