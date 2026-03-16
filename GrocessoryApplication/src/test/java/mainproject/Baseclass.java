package mainproject;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import constants.Constant;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Baseclass {
	Properties pro;
	FileInputStream file;
		public WebDriver driver;  
	@BeforeMethod(alwaysRun=true)
	@Parameters("browsers")
	public void initialiseBrowser(String browsers) throws IOException {
		pro=new Properties();
		file=new FileInputStream(Constant.CONFIGFILE);
		pro.load(file);
		if(browsers.equalsIgnoreCase("chrome")) {
		driver=new ChromeDriver();
	}
		else if(browsers.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver();
		}
		else if(browsers.equalsIgnoreCase("edge")) {
			WebDriverManager.edgedriver().clearResolutionCache().forceDownload().setup();
		driver=new EdgeDriver();
		}
		
		driver.get(pro.getProperty("url"));
		driver.manage().window().maximize();  //maximize the window
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));//way to apply wait
	}
	@AfterMethod(alwaysRun=true)
	public void closeBrowser() {
		//driver.close();//close only the current window
		//driver.quit();//close all window
	}
}
