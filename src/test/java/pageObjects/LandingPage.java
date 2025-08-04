package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import utils.TestContextSetup;

public class LandingPage {
	TestContextSetup testContextSetup;
	WebDriver driver;
	
	By searchFiledLocator=By.xpath("//input[@class='search-keyword']");
	By productNameLocator=By.cssSelector("h4.product-name");
	By topDealsLocator=By.linkText("Top Deals");
	By quantityLocator=By.xpath("//input[@class='quantity']");
	By incrementLocator=By.xpath("//a[@class='increment']");
	By addToCartLocator=By.xpath("//button[text()='ADD TO CART']");
	By cartIconLocator=By.xpath("//a[@class='cart-icon']");
	By proceedToCheckoutLocator=By.xpath("//button[text()='PROCEED TO CHECKOUT']");
	By cartProductNameLocator=By.xpath("//p[@class='product-name']");
	By cartProductQuantityLocator=By.xpath("//p[@class='quantity']");
	
	public LandingPage(WebDriver driver,TestContextSetup testContextSetup) {
		this.driver=driver;
		this.testContextSetup=testContextSetup;
	}
	
	public String verifyLandingPage() {
		return driver.getTitle();
	}
	
	public void searchedProduct(String shortName) {
		testContextSetup.wait.until(ExpectedConditions.visibilityOfElementLocated(searchFiledLocator));
		driver.findElement(searchFiledLocator).sendKeys(shortName);
		testContextSetup.wait.until(driver -> 
		driver.findElement(productNameLocator).getText().toLowerCase().contains(shortName.toLowerCase())
		);
	}
	
	public String getProductName() {
		return driver.findElement(productNameLocator).getText().split("-")[0].trim();
	}

	public void clickOnTopDeals() {
		driver.findElement(topDealsLocator).click();
	}
	
	public void addQuantity(int Quantity) {
		int selectedQunatity=Integer.parseInt(testContextSetup.wait.until(ExpectedConditions.visibilityOfElementLocated(quantityLocator)).getDomAttribute("value"))-1;
		while(selectedQunatity<=Quantity) {
			driver.findElement(incrementLocator).click();
			selectedQunatity++;
		}
		System.out.println("selectedQunatity: "+selectedQunatity);
	}
	
	public void clickOnAddToCart() {
		driver.findElement(addToCartLocator).click();
	}
	
	public void clickOnCartIcon() {
		driver.findElement(cartIconLocator).click();
		String cartProductName=driver.findElement(cartProductNameLocator).getText();
		String cartProductQuantity=driver.findElement(cartProductQuantityLocator).getText();
		System.out.println(cartProductName+" - "+cartProductQuantity);
	}

	public void clickOnProceedToCheckout() {
		testContextSetup.wait.until(ExpectedConditions.elementToBeClickable(proceedToCheckoutLocator)).click();
	}

}
