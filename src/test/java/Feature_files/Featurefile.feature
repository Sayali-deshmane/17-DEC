Feature:

  Background:
    Given user is on login page
    And wait for 2 second
    When user enter valid credentials name "username"
    And user enter valid credentials pass "password"
    And user click on login button

  Scenario: SC1-login page functionality

    And wait for 2 second
    Then user is on homepage

    Scenario: SC2-homepage functiaonlity
      And wait for 2 second
      And user add the products
      And wait for 2 second
      And user click on buy button

      Scenario: SC3 checkout functionality
        And wait for 2 second
        Then user is on checkout page
        And wait for 2 second
        And user click on checkout button

      Scenario: SC4- user fill the details
        And wait for 2 second
        When user enter fname
        And User enter lname
        And user enter postal code
        And wait for 2 second
        And user click on continue button
        And wait for 2 second
        And user click on finished btn
        And wait for 2 second