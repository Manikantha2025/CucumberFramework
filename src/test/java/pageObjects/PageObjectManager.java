package pageObjects;

import org.openqa.selenium.WebDriver;

//import utils.GenericUtils;
import utils.TestContextSetup;

public class PageObjectManager {
	TestContextSetup testContextSetup;
	LandingPage landingPage;
	OfferPage offerPage;
//	GenericUtils genericUtils;
	WebDriver driver;
	CartPage cartPage;
	
	public PageObjectManager(WebDriver driver, TestContextSetup testContextSetup) {
		this.driver=driver;
		this.testContextSetup=testContextSetup;
	}
	
	public LandingPage getLandingPage() {
		landingPage=new LandingPage(driver,testContextSetup);
		return landingPage;
	}
	
	public OfferPage getOfferPage() {
		offerPage=new OfferPage(driver, testContextSetup);
		return offerPage;
	}

//	public GenericUtils getGenericUtils() {
//		genericUtils=new GenericUtils(driver);
//		return genericUtils;
//	}
	
	public CartPage getCartPage() {
		cartPage=new CartPage(driver, testContextSetup);
		return cartPage;
	}
	
}
