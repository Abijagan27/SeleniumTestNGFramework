Feature: Test the SauceDemo user login
  @sanity @TC001
  Scenario: Login using valid username and password
    Given User logged into the application
    Then Verify the homepage title
#
#  @sanity @TC002
#  Scenario Outline: Login using multiple  username and password
#    Given User Enter the username "<username>" and password "<password>"
#    Then Verify the homepage title
#    Examples:
#      | username     |password|
#      |standard_user|secret_sauce|
#      |test_user    |secrter     |
