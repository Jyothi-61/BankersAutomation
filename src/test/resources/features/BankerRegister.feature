Feature:
  Scenario:New Banker Registration
    Given banker should open login page
    Then click on New user Register button
    When banker fills the details username "van1234567899" password "vanya@123" and branch " MUMBAI (MUMB01234567) " and click submit
    Then there will be an alertbox contains "Banker registered successfully!"

  Scenario: Already banker is present
    Given banker should open login page
    Then click on New user Register button
    When banker fills the details username "banker5" password "banker5" and branch "MUMBAI (MUMB01234567)" and click submit
    Then there will be an alertbox contains "Registration failed"
