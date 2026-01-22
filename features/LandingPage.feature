#Author: Alok Barman
Feature: Search and Place the order for Products

  @regression
  Scenario: Search Experience for product search in both home and offers page
    Given user is on GreenCart Landing page
    When user searched with shortname "Tom" and extracted actual name of product
    When user clicks on Top Deals link in Landing page
    When user searched for "Tom" shortname in offers page
    Then validate product name in offers page matches with Landing page

	@ignore
  Scenario Outline: Search Experience for product search in both home and offers page
    Given user is on GreenCart Landing page
    When user searched with shortname '<Name>' and extracted actual name of product
    Then user searched for '<Name>' shortname in offers page
    And validate product name in offers page matches with Landing page

    Examples: 
      | Name |
      | Toma |
      | Beet |
