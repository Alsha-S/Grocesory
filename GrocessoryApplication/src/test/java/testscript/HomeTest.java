package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constants.Constant;
import mainproject.Baseclass;
import pages.HomePage;
import pages.LoginPage;
import utility.ExcelUtility;

public class HomeTest extends Baseclass{
	HomePage home;

	@Test
	public void verifyWhetherUserIsAbleToSuccessfullyLogged() throws IOException {

String usernamevalue=ExcelUtility.getStringData(1, 0, "grologin");
String passwordvalue=ExcelUtility.getStringData(1, 1, "grologin");
		LoginPage login=new LoginPage(driver);
		login.enterusername(usernamevalue).enterpassword(passwordvalue).dologin();
	home.doAdmin();
	login=home.dologout();
	String expected="7rmart supermarket";
	String actual=login.getText();
	Assert.assertEquals(actual, expected,Constant.LOGOUTERROR );


}
}