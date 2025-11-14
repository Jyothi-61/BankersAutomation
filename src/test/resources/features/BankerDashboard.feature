Feature: Dashboard Functionality
  Scenario: Data is present Graph should display
    Given banker is on banker login page
    When banker enters username "banker5" and password "banker5" and click login
    Then banker redirect to banker portal
    When the banker clicks on "Dashboard" button
    Then the graphs should display if data is present
#  Scenario: Data is not present
#    Given banker is on banker login page
#    When banker enters username "banker5" and password "banker5" and click login
#    Then banker redirect to banker portal
#    When the banker clicks on "Dashboard" button
#    Then displays no Accounts and No Customers