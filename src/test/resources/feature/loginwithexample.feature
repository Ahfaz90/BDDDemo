Feature:  Login Action

  Scenario Outline: Successful login with Valid Credentials
    Given User is on the Home page
    When User navigate to Login page
    And User enters "<username>" and "<password>"
    Then message displayed login successfully
    Examples:
      | username                | password     |
      | standard_user           | secret_sauce |
      | locked_out_user         | secret_sauce |
      | problem_user            | secret_sauce |
      | performance_glitch_user | secret_sauce |
