Feature: User login

  Scenario: Successful user login
    Given I navigate to "https://demo.guru99.com/V4/"
    When the page loads
    And I input the login "mngr661881"
    And I input the password "nuzyqem"
    And I click the login button
    Then the page should be redirected
    And I should see the welcome message

  Scenario: User login with wrong password
    Given I navigate to "https://demo.guru99.com/V4/"
    When the page loads
    And I input the login "mngr661881"
    And I input the password "wrongpassword123"
    And I click the login button
    Then failed login alert should be displayed