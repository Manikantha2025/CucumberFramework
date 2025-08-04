package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import utils.TestContextSetup;

public class OfferPage {

	TestContextSetup testContextSetup;
	WebDriver driver;

	By searchFieldLocator=By.cssSelector("#search-field");
	By productNameLocator=By.cssSelector("tbody td:nth-child(1)");
	
	public OfferPage(WebDriver driver, TestContextSetup testContextSetup) {
		this.driver=driver;
		this.testContextSetup=testContextSetup;
	}
	
	public void searchProductName(String shortname) {
		WebElement searchFiledElement= testContextSetup.wait.until(ExpectedConditions.visibilityOfElementLocated(searchFieldLocator));
		searchFiledElement.sendKeys(shortname);
	}
	
	public String getOfferPageProductName() {
		return driver.findElement(productNameLocator).getText();
	}
	
}
