Feature: Search Account Functionality
  Scenario: Search for valid account number
    Given banker is on banker login page
    When banker enters username "banker5" and password "banker5" and click login
    Then banker redirect to banker portal
    When the banker clicks on "Search Account" button
    Then enters the valid account number "SAVI-8E35E9F4"
    Then clicks submit
    Then account details will be displayed

  Scenario: Search for invalid account number
    Given banker is on banker login page
    When banker enters username "banker5" and password "banker5" and click login
    Then banker redirect to banker portal
    When the banker clicks on "Search Account" button
    Then enters the invalid account number "SAVI-8E35E9F46"
    Then clicks submit
    Then shows invalid account number try again
