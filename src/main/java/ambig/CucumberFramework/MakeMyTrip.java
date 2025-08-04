package ambig.CucumberFramework;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class MakeMyTrip {

	@Test
	public void makeMyTrip() throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
//		String stayDestination="Goa";
		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		driver.manage().window().maximize();
		driver.get("https://www.makemytrip.com/");
		By closeModalLocator=By.cssSelector("span.commonModal__close");
		WebElement closeElement=wait.until(ExpectedConditions.elementToBeClickable(closeModalLocator));
		if(closeElement.isDisplayed()) {
			closeElement.click();
		}
		driver.findElement(By.xpath("//span[text()='Hotels']")).click();
		By selectCityLocator=By.cssSelector("input#city");
		WebElement selectCityEle=wait.until(ExpectedConditions.visibilityOfElementLocated(selectCityLocator));
		String cityValue = selectCityEle.getDomAttribute("value");
		System.out.println("selected city: "+cityValue);
		
//		if(cityValue.equalsIgnoreCase(stayDestination)) {
//			selectCityEle.click();
//			driver.findElement(By.xpath("//input[contains(@placeholder, 'Where do')]")).sendKeys(stayDestination);
//			List<WebElement> searchListElements = driver.findElements(By.xpath("//span[@class='blackText']"));
//			for(WebElement listItem:searchListElements) {
//				String cityText=listItem.getText();
//				System.out.println(cityText);
//				if(cityText.equalsIgnoreCase(stayDestination)) {
//					listItem.click();
//				}
//			}
//		}
		//Thread.sleep(5000);
		
		driver.findElement(By.cssSelector("button#hsw_search_button")).click();
		
		By starCategoryLocator=By.id("STAR_CATEGORY");
		WebElement starCategoryEle=wait.until(ExpectedConditions.visibilityOfElementLocated(starCategoryLocator));
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", starCategoryEle);
		driver.findElement(By.xpath("//span[text()='4 Star']")).click();

		By hotelCardsLocator=By.xpath("//div[contains(@id,'Listing_hotel')]");
		List<WebElement>hotelCards=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(hotelCardsLocator));
		List<Hotel> hotels=new ArrayList<>();
	
		for(int i=0;i<10;i++) {
			WebElement card=hotelCards.get(i);
			String hotelName=card.findElement(By.id("hlistpg_hotel_name")).getText();
			Double rating=Double.parseDouble(card.findElement(By.id("hlistpg_hotel_user_rating")).getText());
			int price=Integer.parseInt(card.findElement(By.id("hlistpg_hotel_shown_price")).getText().replaceAll("[^0-9]", ""));
			
			hotels.add(new Hotel(hotelName,rating,price));
		}
		hotels.sort(Comparator.comparingInt(a->a.price));
		System.out.println(hotels);
		List<Hotel> filteredHotels=new ArrayList<>();
		for(Hotel h:hotels) {
			if(h.rating>4.5) {
				filteredHotels.add(h);
			}
		}
		System.out.println("filteredHotels: "+filteredHotels);
		
		List<Hotel> cheapestFive=filteredHotels.subList(0, Math.min(5, filteredHotels.size()));
		System.out.println("cheapestFive: "+cheapestFive);
	}
}

class Hotel{
	String hotelName;
	Double rating;
	int price;
	
	Hotel(String hotelName,Double rating,int price){
		this.hotelName=hotelName;
		this.rating=rating;
		this.price=price;
	}
	
	@Override
	public String toString() {
		return "Hotel Name: "+hotelName + " | Rating: " + rating + " | Price: ₹" + price;
	}
}
