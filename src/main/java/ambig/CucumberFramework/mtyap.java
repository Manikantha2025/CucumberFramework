package ambig.CucumberFramework;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class mtyap {
	
	@Test
	public void paytmAutomation() throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		driver.get("https://paytm.com/");
		WebElement rechargeAndBillsEle= driver.findElement(By.xpath("//li[text()='Recharge & Bills']"));
		Actions actions=new Actions(driver);
		actions.moveToElement(rechargeAndBillsEle).perform();
		driver.findElement(By.linkText("Mobile Recharge")).click();
		
		String parentWindowId=driver.getWindowHandle();
		System.out.println(parentWindowId);
		Set<String> allWids=driver.getWindowHandles();
		for(String wid:allWids) {
			System.out.println(wid);
			Thread.sleep(2000);
			if(wid!=parentWindowId) {
				driver.switchTo().window(wid);
				if(driver.getCurrentUrl().contains("recharge")) {
					System.out.println("landed on Recharge Page");
				}
			}
		}
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Recharge or Pay Mobile Bill']")));
		WebElement prepaidEle=driver.findElement(By.id("radio0"));
		if(!prepaidEle.isSelected()) {
			prepaidEle.click();
			System.out.println("Prepaid radio button is selected");
		}
		WebElement mobileNumberEle= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='tel']")));
		mobileNumberEle.sendKeys("8217210037");
		driver.findElement(By.xpath("//img[@alt='close']")).click();
		driver.findElement(By.xpath("//label[text()='Operator']/..//input[@type='text']")).click();
		driver.findElement(By.xpath("//span[text()='Jio']")).click();
		driver.findElement(By.xpath("//span[text()='Karnataka']")).click();
		driver.findElement(By.xpath("//label[text()='Amount']/..//input[@type='text']")).sendKeys("100");
	}

}
