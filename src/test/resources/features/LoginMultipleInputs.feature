Feature: Orange HRM
  Scenario Outline: Login with multiple username and password

    Given I am on loginpage
    When I enter "<username>" and "<password>"
    And I click on login button
    Then I should be try to login
    Examples:
      | username  | password  |
      | Subiya    | asv@34    |
      | firdose1  | 788%4df   |
      | Admin     | admin123  |