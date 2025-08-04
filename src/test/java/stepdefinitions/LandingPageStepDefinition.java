package stepdefinitions;

import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pageObjects.LandingPage;
import utils.TestContextSetup;

public class LandingPageStepDefinition {
	TestContextSetup testContextSetup;
	LandingPage landingPage;
	
	public LandingPageStepDefinition(TestContextSetup testContextSetup) {
		this.testContextSetup=testContextSetup;
		this.landingPage =testContextSetup.pageObjectManager.getLandingPage();
	}
	
	@Given("User is on Greencart landing page")
	public void user_is_on_greencart_landing_page() {
		Assert.assertEquals(landingPage.verifyLandingPage(), "GreenKart - veg and fruits kart", "User is not landed on Greencart page");
	}
	
	@When("^User searched with shortname (.+) and extracted actual name of product$")
	public void user_searched_with_shortname_and_extracted_actual_name_of_product(String shortName) throws InterruptedException {
		landingPage.searchedProduct(shortName);
		testContextSetup.landingPageProductName=landingPage.getProductName();
		System.out.println(testContextSetup.landingPageProductName);
	}

	@When("Adds <{int}> quantities of the searched product")
	public void adds_quantities_of_the_searched_product(Integer int1) {
	    landingPage.addQuantity(3);
	}
	
	@When("Clicks on the Add to Cart button")
	public void clicks_on_the_add_to_cart_button() {
		landingPage.clickOnAddToCart();
	}
	
	@When("Clicks on the cart icon")
	public void clicks_on_the_cart_icon() {
		landingPage.clickOnCartIcon();
	}
	@When("Clicks on the Proceed to Checkout button")
	public void clicks_on_the_proceed_to_checkout_button() {
	    landingPage.clickOnProceedToCheckout();
	}
}
