Feature: Post feature of facebook
  this will test the functionality at users wall

    Scenario: Post a message on user wall
  Given User should be logged in and should be present on his wall
  When I type the message in the box
  And Click on post button
  Then the msg should get posted.

      Scenario: Post a video on user wall
        Given User should be logged in and should be present on his wall
        When User supply the youtube link in the tesxtbox
        And Click on post button
        Then The video should have proper thumbnail.
