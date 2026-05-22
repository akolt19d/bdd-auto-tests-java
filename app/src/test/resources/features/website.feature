Feature: Website Navigation

  Scenario: Open a website
    Given I navigate to "https://example.com"
    When the page loads
    Then the page title should contain "Example Domain"
