package ambig.CucumberFramework;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SkyScannerAutomation {
	
	
	@Test
	public void skyScannerAutomation() throws InterruptedException {
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			
			driver.get("https://www.skyscanner.co.in/");
//			Thread.sleep(10);
			driver.findElement(By.id("originInput-input")).sendKeys("India");
			List<WebElement> searchedCityCards=driver.findElements(By.xpath("//span[contains(@class,'AutoSuggestComponents_SuggestionValue')]"));
			for (WebElement cityText : searchedCityCards) {
				String cityName=cityText.getText();
				System.out.println(cityName);
			}
			
			By firstCity=By.xpath("(//span[contains(@class,'AutoSuggestComponents_SuggestionValue')])[1]");
			driver.findElement(firstCity).click();
			
			driver.findElement(By.id("destinationInput-input")).sendKeys("United Kingdom");
			List<WebElement> searchedCityDestCards=driver.findElements(By.xpath("//span[contains(@class,'AutoSuggestComponents_SuggestionValue')]"));
			for (WebElement cityText : searchedCityDestCards) {
				String cityName=cityText.getText();
				System.out.println(cityName);
			}
			driver.findElement(By.xpath("(//span[contains(@class,'AutoSuggestComponents_SuggestionValue')])[1]")).click();
			driver.findElement(firstCity).click();
			driver.findElement(By.xpath("//button[text()='Apply']")).click();
			driver.findElement(By.xpath("//button[text()='Search']")).click();
			
			
			//to get the details
			List<WebElement> cityCards=driver.findElements(By.xpath("//div[@data-testid='description-container']"));
			List<HotelDetails> hotelDetails=new ArrayList<HotelDetails>();
			for (WebElement cityCard : cityCards) {
				String cityName=cityCard.findElement(By.xpath("//div[contains(@class='PlaceCard_nameContent')]")).getText();
				int flightPrice=Integer.parseInt(cityCard.findElement(By.xpath("//a[@data-testid='flights-link']//div[contains(@class,'PriceDescription_priceContainer')]")).getText().replace("^0-9", ""));
				int hotelPrice=Integer.parseInt(cityCard.findElement(By.xpath("//a[@data-testid='hotels-link']//div[contains(@class,'PriceDescription_priceContainer')]")).getText());
			
				hotelDetails.add(new HotelDetails(cityName,flightPrice,hotelPrice));
			}
			
			hotelDetails.sort(Comparator.comparingInt(a-> a.flightPrice));
	}
	
	
	class HotelDetails{
		String cityName;
		int flightPrice;
		int hotelPrice;
		
		public HotelDetails(String cityName, int flightPrice, int hotelPrice) {
			super();
			this.cityName = cityName;
			this.flightPrice = flightPrice;
			this.hotelPrice = hotelPrice;
		}
		public String getCityName() {
			return cityName;
		}
		public void setCityName(String cityName) {
			this.cityName = cityName;
		}
		public int getFlightPrice() {
			return flightPrice;
		}
		public void setFlightPrice(int flightPrice) {
			this.flightPrice = flightPrice;
		}
		public int getHotelPrice() {
			return hotelPrice;
		}
		public void setHotelPrice(int hotelPrice) {
			this.hotelPrice = hotelPrice;
		}
		@Override
		public String toString() {
			return "HptelDetails [cityName=" + cityName + ", flightPrice=" + flightPrice + ", hotelPrice=" + hotelPrice
					+ "]";
		}
	}
	

}
