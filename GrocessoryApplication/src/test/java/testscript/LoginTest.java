package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import constants.Constant;
import mainproject.Baseclass;
import pages.HomePage;
import pages.LoginPage;
import utility.ExcelUtility;

public class LoginTest extends Baseclass{
	HomePage page;
	@Test(priority=1,description="user is tryig to login with valid credentials",groups= {"smoke"})
	 public void verifyWhetherUserIsAbleToLoginWithValidCredentials() throws IOException {
			String usernamevalue=ExcelUtility.getStringData(1, 0, "grologin");
			String passwordvalue=ExcelUtility.getStringData(1, 1, "grologin");
		LoginPage login=new LoginPage(driver);
		login.enterusername(usernamevalue).enterpassword(passwordvalue);
		page=login.dologin();
		//Assertion True method
		boolean dashboardvalue= login.isDashboardDisplayed();
		Assert.assertTrue(dashboardvalue,Constant.VALIDCREDENTIALERROR);//we can't directly call the assert method, so we have to declare a boolean variable.  
		
	}
		@Test(priority=2,description="user is trying to login with invalid credentials",retryAnalyzer=retry.Retry.class)
		public void verifyWhetherUserIsAbleToLoginWithInValidCredentials() throws IOException {
			String usernamevalue=ExcelUtility.getStringData(2, 0, "grologin");
			String passwordvalue=ExcelUtility.getStringData(2, 1, "grologin");
		LoginPage login=new LoginPage(driver);
		login.enterusername(usernamevalue).enterpassword(passwordvalue).dologin();
		//AssertEqual method 
		String expected="7rmart supermarket";//store expected value
		String actual=login.getText();//store actual value
		Assert.assertEquals(actual, expected,Constant.INVALIDCREDENTIALERROR);
		 }
		@Test(priority=3,description="user is trying to login with invalid id and valid password")
		public void verifyWhetherUserIsAbleToLoginWithInValidIdAndValidPassword() throws IOException {
			String usernamevalue=ExcelUtility.getStringData(3, 0, "grologin");
			String passwordvalue=ExcelUtility.getStringData(3, 1, "grologin");
		LoginPage login=new LoginPage(driver);
		login.enterusername(usernamevalue).enterpassword(passwordvalue).dologin();
		String expected="7rmart supermarket";
		String actual=login.getText();
		Assert.assertEquals(actual, expected,Constant.INVALIDCREDENTIALERROR);
		 }
		@Test(priority=4,groups= {"smoke"},description="user is trying to login with valid id and invalid password ",dataProvider="loginProvider" )
		public void verifyWhetherUserIsAbleToLoginWithValidIdAndInValidPassword(String usernamevalue,String passwordvalue) throws IOException {
			//String usernamevalue=ExcelUtility.getStringData(4, 0, "grologin");
		//	String passwordvalue=ExcelUtility.getStringData(4, 1, "grologin");
		LoginPage login=new LoginPage(driver);
		login.enterusername(usernamevalue).enterpassword(passwordvalue).dologin();
		String expected="7rmart supermarket";
		String actual=login.getText();
		Assert.assertEquals(actual, expected,Constant.INVALIDCREDENTIALERROR);
		 }
@DataProvider(name="loginProvider")
public Object[][]getDataFromDataProvider()throws IOException{
	return new Object[][] {new Object[] {"admin","admin22"},new Object[] {"admin123","123"},
	//newObject[]{ExcelUtility.getStringData(3,
	//O,"Login"),ExcelUtility.getStringData(3,1,"Login")}
	};
    }
}
