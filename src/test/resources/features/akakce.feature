Feature: Akakce Laptop Search and Filtering

  Scenario: Search laptop, filter and verify product detail
    Given User opens the Akakce application
    When User selects continue without membership option
    And User types "Laptop" in the search box and searches
    And User clicks the Filter button
    And User selects "4K" option and clicks Show Products button
    And User selects Highest Price from sorting options
    And User clicks on the 10th product and clicks Go to Product button
    Then User verifies that Go to Seller button is displayed on product detail screen
