package ambig.CucumberFramework;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GreenCart {
	
	String productName="Tomato";
	String actualProductName;

	@Test
	public void greenCartTest() throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
	
		By searchFiledLocator=By.xpath("//input[@class='search-keyword']");
		wait.until(ExpectedConditions.visibilityOfElementLocated(searchFiledLocator));
		driver.findElement(searchFiledLocator).sendKeys("Tomato");

		By productNameLocator=By.cssSelector("h4.product-name");
		wait.until(d -> 
			d.findElement(productNameLocator).getText().toLowerCase().contains(productName.toLowerCase())
		);

		actualProductName=driver.findElement(productNameLocator).getText().split("-")[0].trim();
		System.out.println(actualProductName);
		
		driver.findElement(By.xpath("//button[text()='ADD TO CART']")).click();
		driver.findElement(By.xpath("//a[@class='cart-icon']")).click();
		String cartProduct=driver.findElement(By.xpath("//div[@class='product-info']")).getText();
		System.out.println(cartProduct);
		driver.findElement(By.xpath("//button[text()='PROCEED TO CHECKOUT']")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text()='Place Order']"))).click();
		
		WebElement selectElement=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//select")));
		Select select=new Select(selectElement);
		selectElement.click();
		select.selectByValue("India");
		
		driver.findElement(By.xpath("//input[@type='checkbox']")).click();
		driver.findElement(By.xpath("//button[text()='Proceed']")).click();
		String Text=driver.findElement(By.xpath("//div[@class='products']")).getText();
		if(Text.contains("successfully")) {
			System.out.println("Order Placed successfully");
		}
		
		wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Top Deals"))).click();
		String parentWindowId=driver.getWindowHandle();
		Set<String>allWindowIds=driver.getWindowHandles();
		for(String wid:allWindowIds) {
			if(wid!=parentWindowId) {
				driver.switchTo().window(wid);
				if(driver.getCurrentUrl().contains("offers")) {
					System.out.println("we are in top deals");
					driver.findElement(By.cssSelector("#search-field")).sendKeys(productName);
					String text=driver.findElement(By.xpath("//tbody//td[1]")).getText();
					Assert.assertEquals(actualProductName, text);
				}
			}
		}
		
		String DeliveryDate=driver.findElement(By.xpath("//input[@name='date']")).getDomAttribute("Value");
		System.out.println(DeliveryDate);
	}
}
