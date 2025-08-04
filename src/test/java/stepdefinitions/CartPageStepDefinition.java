package stepdefinitions;

import io.cucumber.java.en.Then;
import pageObjects.CartPage;
import utils.TestContextSetup;

public class CartPageStepDefinition {
	TestContextSetup testContextSetup;
	CartPage cartPage;
	
	public CartPageStepDefinition(TestContextSetup testContextSetup) {
		this.testContextSetup=testContextSetup;
		this.cartPage=testContextSetup.pageObjectManager.getCartPage();
	}
	
	@Then("Cart page should be displayed with the added product")
	public void cart_page_should_be_displayed_with_the_added_product() {
		System.out.println(cartPage.getCartPageProductName()); 
		System.out.println(cartPage.getCartPageProductQuantity());
	}
	
	@Then("User clicks on the Place Order button")
	public void user_clicks_on_the_place_order_button() {
		cartPage.clickOnPlaceOrder();
	}
	
	@Then("Order should be successfully placed")
	public void order_should_be_successfully_placed() {
	   System.out.println(cartPage.getSuccessMessage());
	}

}
