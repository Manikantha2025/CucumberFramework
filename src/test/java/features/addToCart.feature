Feature: Add product to cart and place the order

@PlaceOrder
 Scenario: Search and add product to cart with quantity 3 and place the order
    Given User is on Greencart landing page
    When User searched with shortname Bro and extracted actual name of product
    And Adds <3> quantities of the searched product
    And Clicks on the Add to Cart button
    And Clicks on the cart icon
    And Clicks on the Proceed to Checkout button
    Then Cart page should be displayed with the added product
    And User clicks on the Place Order button
    Then Order should be successfully placed