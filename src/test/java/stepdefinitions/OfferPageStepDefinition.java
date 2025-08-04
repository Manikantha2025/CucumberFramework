package stepdefinitions;

import org.testng.Assert;

import io.cucumber.java.en.Then;
import pageObjects.LandingPage;
import pageObjects.OfferPage;
import utils.TestContextSetup;

public class OfferPageStepDefinition {
	String offersPageProductName;
	TestContextSetup testContextSetup;
	OfferPage offerPage;

	public OfferPageStepDefinition(TestContextSetup testContextSetup) {
		this.testContextSetup=testContextSetup;
		this.offerPage =testContextSetup.pageObjectManager.getOfferPage();
	}
	
	@Then("^User searched for same shortname (.+) in offers page$")
	public void user_searched_for_same_shortname_in_offers_page(String shortname) {
		switchToOffersPage();
		offerPage.searchProductName(shortname);
		offersPageProductName=offerPage.getOfferPageProductName();
		System.out.println(offersPageProductName);
	}
	
	public void switchToOffersPage() {
		LandingPage landingPage=testContextSetup.pageObjectManager.getLandingPage();
		landingPage.clickOnTopDeals();
//		testContextSetup.pageObjectManager.getGenericUtils().switchToChildWindow();
		testContextSetup.genericUtils.switchToChildWindow();
		}
	
	@Then("Validate product name in offers page matches with landing page")
	public void validate_product_name_in_offers_page_matches_with_landing_page() {
		Assert.assertEquals(offersPageProductName, testContextSetup.landingPageProductName);
	}
}
