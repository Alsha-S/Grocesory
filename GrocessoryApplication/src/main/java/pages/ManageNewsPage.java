package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManageNewsPage {
	public WebDriver driver;
	 public ManageNewsPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);	
	}
@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/news/add'  and  @class='btn btn-rounded btn-danger']") private WebElement newoption;	 
@FindBy(id="news")private WebElement enternews;
@FindBy(xpath = "//button[text()='Save']") private WebElement saveoption;
@FindBy(xpath="//div[@class='alert alert-success alert-dismissible']")private WebElement alertdisplay;
@FindBy(xpath="//a[@href='javascript:void(0)' and @class='btn btn-rounded btn-primary']")private WebElement searchoption;
@FindBy(name="un")private WebElement searchnews;
@FindBy(name="Search")private WebElement clicksearch;
@FindBy(xpath = "//a[@href='http://groceryapp.uniqassosiates.com/admin/news/index?page_ad=1']")private WebElement textdispay;

public ManageNewsPage clickNew() {
	newoption.click();
	return this;
}
public ManageNewsPage enterNewNews(String newNews) {
	enternews.sendKeys(newNews);
	return this;
}
public ManageNewsPage clickSave() {
	saveoption.click();
	return this;
}
public boolean getdisplay() {
	return alertdisplay.isDisplayed();
}
public ManageNewsPage clickSearch() {
	searchoption.click();
	return this;
}
public ManageNewsPage searchNews(String newmessageinput) {
	searchnews.sendKeys(newmessageinput);
	return this;
}
public ManageNewsPage click() {
	clicksearch.click();
	return this;
}
public boolean getTextdisplay() {
	return textdispay.isDisplayed();
}

}