Feature: Search and Place the order for Productss

@OffersPage
Scenario Outline: Search Experience of product search in both home and offers page
Given User is on Greencart landing page
When User searched with shortname <Name> and extracted actual name of product
Then User searched for same shortname <Name> in offers page
And  Validate product name in offers page matches with landing page

Examples:
|Name|
|Tom|
|Beet|