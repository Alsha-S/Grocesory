package utility;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class PageUtility {
	private static final JavascriptExecutor javascriptexecuter=null;
public void selectDragDropWithValue(WebElement element,String value) {
	Select object=new Select(element);
object.selectByValue(value);

}
public void selectDragDropWithIndex(WebElement element,String value) {
	Select object=new Select(element);

object.selectByIndex(2);

}
public void selectDragDropWithText(WebElement element,String value) {
	Select object=new Select(element);
object.selectByVisibleText(value);

}
public void clickSave(WebElement element,String value) {
	element.click();
}
public void enterText(WebElement element,String textvalue) {
	element.sendKeys(textvalue);
}
public void toscrollWindow(WebElement element,String value) {
	JavascriptExecutor js =(javascriptexecuter);
	js.executeScript("window.scrollBy(0,350)", "");
}
public void clearText(WebElement element,String value) {
	element.clear();
}
}