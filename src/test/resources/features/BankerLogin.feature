Feature:
  Scenario: Validate Valid Banker credentials
    Given banker is on banker login page
    When banker enters username "banker5" and password "banker5" and click login
    Then banker redirect to banker portal

  Scenario: Validate invalid Banker credentials
    Given banker is on banker login page
    When banker enters username "sefuuuuwr2" and password "123456" and click login
    Then alert box should display User not found

  Scenario: Validate Valid Banker invalid password
    Given banker is on banker login page
    When banker enters username "banker5" and password "fghj" and click login
    Then alert box should display Password doesnot match