Feature: Test Login functionality

  Scenario Outline: Check login is successful with login credentials
    Given Browser is open
    And user is on login page
    When user enters <userame> and <password>
    And click on login
    Then user is navigated to home page

    Examples:
      | username        | password     |
      | standard_user   | secret_sauce |
      | locked_out_user | secret_sauce |