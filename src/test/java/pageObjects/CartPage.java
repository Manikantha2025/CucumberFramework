package pageObjects;

import java.awt.TextArea;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import utils.TestContextSetup;

public class CartPage {
	
	WebDriver driver;
	TestContextSetup testContextSetup;
	
	By productNameLocator=By.xpath("//p[@class='product-name']");
	By productQuantityLocator=By.xpath("//p[@class='quantity']");
	By placeOrderLocator=By.xpath("//button[text()='Place Order']");
	By selectCountryLocator=By.tagName("select");
	By agreeCheckboxLocator=By.xpath("//input[@type='checkbox']");
	By proceedLocator=By.xpath("//button[text()='Proceed']");
	By successMessageLocator=By.xpath("//div[@class='products']");
	
	public CartPage(WebDriver driver, TestContextSetup testContextSetup) {
		this.driver=driver;
		this.testContextSetup=testContextSetup;
	}
	
	public String getCartPageProductName() {
		return testContextSetup.wait.until(ExpectedConditions.presenceOfElementLocated(productNameLocator)).getText();
	}

	public String getCartPageProductQuantity() {
		return driver.findElement(productQuantityLocator).getText();
	}
	
	public void clickOnPlaceOrder() {
		testContextSetup.wait.until(ExpectedConditions.elementToBeClickable(placeOrderLocator)).click();
	}
	
	public String getSuccessMessage() {
		WebElement selectElement=testContextSetup.wait.until(ExpectedConditions.visibilityOfElementLocated(selectCountryLocator));
		Select select=new Select(selectElement);
		selectElement.click();
		select.selectByValue("India");
		driver.findElement(agreeCheckboxLocator).click();
		driver.findElement(proceedLocator).click();
		return driver.findElement(successMessageLocator).getText();
	}
}
