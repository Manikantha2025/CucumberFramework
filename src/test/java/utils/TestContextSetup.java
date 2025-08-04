package utils;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import pageObjects.PageObjectManager;

public class TestContextSetup {
	public WebDriver driver;
	public String landingPageProductName;
	public WebDriverWait wait;
	public PageObjectManager pageObjectManager;
	public TestBase testBase;
	public GenericUtils genericUtils;

	public TestContextSetup() throws IOException {
		testBase=new TestBase();
		driver=testBase.webDriverManager();
		wait =new WebDriverWait(driver, Duration.ofSeconds(20));
		pageObjectManager=new PageObjectManager(driver,this);
		genericUtils=new GenericUtils(driver);
	}
}
