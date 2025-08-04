package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class TestBase {
	public WebDriver driver;
	
	public WebDriver webDriverManager() throws IOException{
		FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"//src//test//resources//global.properties");
		Properties prop=new Properties();
		prop.load(fis);
//		to achieve parameterization we should create the variable and we can the value while running from command line
//		to read the browser from property file
		String browser_properties=prop.getProperty("browser"); 
//		to read the browser from command line
		String browser_maven=System.getProperty("browser");
		String browser=browser_maven!=null? browser_maven:browser_properties;
		if(driver==null) {
			if(browser.equalsIgnoreCase("chrome")) {
				driver=new ChromeDriver();
			}else if(browser.equalsIgnoreCase("firefox")) {
				driver=new FirefoxDriver();
			}else if(browser.equalsIgnoreCase("msedge")) {
				driver=new EdgeDriver();
			}
			driver.manage().window().maximize();
			driver.get(prop.getProperty("url"));
		}
		
//		if(driver==null) {
//			if(prop.getProperty("browser").equalsIgnoreCase("chrome")) {
//				driver=new ChromeDriver();
//			}else if(prop.getProperty("browser").equalsIgnoreCase("firefox")) {
//				driver=new FirefoxDriver();
//			}else if(prop.getProperty("browser").equalsIgnoreCase("msedge")) {
//				driver=new EdgeDriver();
//			}
//			driver.manage().window().maximize();
//			driver.get(prop.getProperty("url"));
//		}
		return driver;
	}
}
