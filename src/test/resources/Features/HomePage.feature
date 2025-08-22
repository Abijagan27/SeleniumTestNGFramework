Feature: Test the SauceDemo user Homepage
  @sanity @regression
  Scenario: HomePage validation
    Given User logged into the application
    Then Verify the homepage title
    Then Verify the product title


