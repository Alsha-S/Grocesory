package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage{
		public WebDriver driver;
		public HomePage(WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements(driver, this);
		}
		@FindBy(xpath="//a[@data-toggle='dropdown']") private WebElement admin;//create web element for admin
		@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/logout' and @class='dropdown-item']") private WebElement logout;//create web element for logout
		@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-admin' and @ class='small-box-footer']") private WebElement moreinfo;
		@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-news' and @class='active nav-link']") private WebElement manageNewsMoreinfo;
		@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-admin'and@class='small-box-footer']") private WebElement managecontactinfo;

		public HomePage doAdmin() {//method to click admin
			admin.click();
			return this;
		}
		public LoginPage dologout() {//method to click logout
			logout.click();
			return new LoginPage(driver);
			
		}
		public AdminPage clickmoreinfo() {
			moreinfo.click();
			return new AdminPage(driver);
		}
	   public ManageContactPage clickmanagecontactinfo() {
	managecontactinfo.click();
		return new ManageContactPage(driver);}
	
		public ManageNewsPage clickManageNewsMoreInfo() {
			manageNewsMoreinfo.click();	
			return new ManageNewsPage(driver);
			}
	}


