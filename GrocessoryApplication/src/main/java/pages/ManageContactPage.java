package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManageContactPage {
	public WebDriver driver;//instance variable
	 public ManageContactPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
@FindBy(xpath="//a[contains(@href,'https://groceryapp.uniqassosiates.com/admin/contact/edit_contact?edit=1')and contains(@class,'btn btn-sm btn btn-primary btncss')]") private WebElement actionoption;
@FindBy(id = "phone") private WebElement phonenumber;
@FindBy(id="email") private WebElement emailid;
@FindBy(xpath = "//button[@class='btn btn-block-sm btn-info']") private WebElement updateoption;
@FindBy(xpath = "//div[@class='alert alert-success alert-dismissible']") private WebElement alertdisplay;
	 public void clickActionOption() {
	actionoption.click();
	 }
	 public ManageContactPage clearPhonenumber() {
		 phonenumber.clear();
		 return this;
	 }
	 public ManageContactPage updatephonenumber(String phonenumbervalue) {
		 phonenumber.sendKeys(phonenumbervalue);
		return this;
	 }
	 public ManageContactPage clearmailid() {
		 emailid.clear();
		 return this;
	 }
	 public ManageContactPage updatermailid(String mailidvalue) {
		 emailid.sendKeys(mailidvalue);
		 return this;
	 }
	 public ManageContactPage clickUpdateoption() {
		 JavascriptExecutor js = (JavascriptExecutor)driver;//casting
			js.executeScript("arguments[0].click();", updateoption);
			return this;
	 }
	 public boolean getdisplay() {
		 return alertdisplay.isDisplayed();
	 }
}
