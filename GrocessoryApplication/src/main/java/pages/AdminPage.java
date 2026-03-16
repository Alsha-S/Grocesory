package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import utility.PageUtility;

public class AdminPage {
	public WebDriver driver;
	PageUtility page=new PageUtility();
	public AdminPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
@FindBy(xpath="//a[@class='btn btn-rounded btn-danger']") private WebElement newicon;
@FindBy(id="username") private WebElement adminusername;
@FindBy(id="password") private WebElement adminpassword;
@FindBy(id="user_type") private WebElement adminusertype;
@FindBy(xpath="//button[@class='btn btn-block-sm btn-danger'and @ name='Create']") private WebElement save;
@FindBy(xpath="//div[@class='alert alert-success alert-dismissible']")private WebElement alertdisplay;
@FindBy(xpath="//a[@onclick='click_button(2)']") private WebElement search;
@FindBy(id="un") private WebElement searchUserId;
@FindBy(id="ut") private WebElement adminuser;
@FindBy(xpath="//button[@name='Search']") private WebElement finalsearch; 
@FindBy(xpath="//a[@href='http://groceryapp.uniqassosiates.com/admin/user/index?un=alsha&ut=admin&Search=sr&page_ad=1'and @class='page-link']")private WebElement searchresult;

//@FindBy(xpath="//button[@class='close']") private WebElement close;

public AdminPage clicknew() {
	newicon.click();
	return this;
}
public AdminPage enteradminusername(String adminuser) {
	adminusername.sendKeys(adminuser);
	return this;
}
public AdminPage enteradminpassword(String adminpass) {
	adminpassword.sendKeys(adminpass);
	return this;
}

public AdminPage dropdown() {
	page.selectDragDropWithValue(adminusertype, "Admin");
	return this;
	//Select drop=new Select(adminusertype);
//drop.selectByVisibleText("Admin");
}
public AdminPage savebutton() {
	save.click();
	return this;
}
public boolean alert() {
	return alertdisplay.isDisplayed();
}
public AdminPage searchbutton() {
	search.click();
	return this;
}
public AdminPage searchName(String adminuser) {
	searchUserId.sendKeys(adminuser);
	return this;
}
public AdminPage searchType() {
	page.selectDragDropWithValue(adminuser, "Admin");
	return this;
	//Select drop=new Select(adminuser);
	//drop.selectByVisibleText("Admin");
}
public AdminPage finishSearch() {
	finalsearch.click();
	return this;
}
public boolean usersearch() {
	return searchresult.isDisplayed();
}

}
