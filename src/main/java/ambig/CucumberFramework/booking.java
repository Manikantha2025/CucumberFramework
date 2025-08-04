package ambig.CucumberFramework;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class booking {
	String stayDestination="Goa";

	@Test
	public void bookingTest() throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		driver.get("https://www.booking.com/");
		
		driver.findElement(By.xpath("//input[contains(@placeholder,'Where are you going')]")).sendKeys(stayDestination);
		
		By dropsownListLocator=By.xpath("//li[contains(@id,'autocomplete-result')]");
		List<WebElement>searchedCards=wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(dropsownListLocator));
		for(int i=0;i<searchedCards.size();i++) {
			try {
				WebElement card=driver.findElements(dropsownListLocator).get(i); 
				if(card.getText().equalsIgnoreCase(stayDestination)) {
					card.click();
					break;
				}
			}catch (StaleElementReferenceException e) {
				System.out.println("Stale element encountered. Retrying...");
				i--;
			}
		}

		driver.findElement(By.xpath("//button[@data-testid='searchbox-dates-container']")).click();
		driver.findElement(By.xpath("//span[@aria-label='Mo 21 July 2025']")).click();
		driver.findElement(By.xpath("//span[@aria-label='Fr 25 July 2025']")).click();
		driver.findElement(By.xpath("//span[text()='Search']")).click();
		By searchResultsLocator=By.xpath("//h1[contains(@aria-label,'Search results updated.')]");
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(searchResultsLocator));
		
		By dismissSignInLocator=By.xpath("//button[@aria-label='Dismiss sign-in info.']");
		List<WebElement> signInElements= wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(dismissSignInLocator));
		if(!signInElements.isEmpty()) {
			WebElement signInElement=signInElements.get(0);
			signInElement.click();
			System.out.println("Signin popup closed");
		}
		
		//Filter by 4-star hotels
		WebElement propertyRating=driver.findElement(By.xpath("//span[text()='Property rating']"));
		((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", propertyRating);
		propertyRating.findElement(By.xpath("//div[text()='4 stars']")).click();
		By hotelCardsLocator=By.xpath("//div[@data-testid='property-card-container']");
		
		List<WebElement> hotelCards=wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(hotelCardsLocator));
		System.out.println(hotelCards.size());
		List<HotelDetails> hotelDetails=new ArrayList<HotelDetails>();
		for (int i=1;i<=10;i++) {
			WebElement card=hotelCards.get(i-1);
			String hotelName=card.findElement(By.xpath("(//div[@data-testid='title'])["+i+"]")).getText();
			Double rating=Double.parseDouble(card.findElement(By.xpath("(//div[@data-testid='review-score']/div[2])["+i+"]")).getText());
			int price=Integer.parseInt(card.findElement(By.xpath("(//span[@data-testid='price-and-discounted-price'])["+i+"]")).getText().replaceAll("[^0-9]", ""));

			hotelDetails.add(new HotelDetails(hotelName, rating, price));
		}
		//sorting
		hotelDetails.sort(Comparator.comparingInt(a->a.price));
		//creating a list of hotels with rating above 8.0
		List<HotelDetails> ratingFilteredHotels=new ArrayList<HotelDetails>();
		for (HotelDetails ratingFilter : hotelDetails) {
			if(ratingFilter.rating>8.0) {
				ratingFilteredHotels.add(ratingFilter);
			}
		}
		//Creating a list of cheapest 5 hotels
		List<HotelDetails> cheapestFive=ratingFilteredHotels.subList(0, Math.min(5, ratingFilteredHotels.size()));
		System.out.println("cheapest Five Hotels: "+cheapestFive);
	}
}

class HotelDetails{
	String hotelName;
	Double rating;
	int price;
	
	public HotelDetails(String hotelName, Double rating, int price) {
		super();
		this.hotelName = hotelName;
		this.rating = rating;
		this.price = price;
	}

	@Override
	public String toString() {
		return "HotelDetails: [hotelName=" + hotelName + ", rating=" + rating + ", price=" + price + "]";
	}	
}
