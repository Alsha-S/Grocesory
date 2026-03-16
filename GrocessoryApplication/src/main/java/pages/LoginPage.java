package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utility.WaitUtility;

public class LoginPage {
	public WebDriver driver;
	WaitUtility utility=new WaitUtility();
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(name="username") private WebElement user;
	@FindBy(name="password") private WebElement password;
	@FindBy(xpath="//button[@class='btn btn-dark btn-block']") private WebElement signin;
	@FindBy(xpath="//p[text()='Dashboard']") private WebElement dashboard;
	@FindBy(xpath="//b[text()='7rmart supermarket']") private WebElement title;
	public LoginPage enterusername(String usernamevalue) {
		 user.sendKeys(usernamevalue);
		 return this;
	}
	public LoginPage enterpassword(String passwordvalue) {
		password.sendKeys(passwordvalue);
		return this;
	}
	public HomePage dologin() {
		utility.waitUntilElementToBeClickable(driver, signin);//apply wait before sighin
		signin.click();
		return new HomePage(driver);
	}
	public boolean isDashboardDisplayed() {
return dashboard.isDisplayed();
		}

public String getText() {
return title.getText();	
}
}
