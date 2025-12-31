Feature: Testing Demo

  @1
  Scenario: Testing Login Page
    Given User enter the URL
    Then Enter the User Name
    Then Enter the password
    Then Click the Login Button
    When Click the back button

  @2
  Scenario Outline: Create a new Account
    Given User enter the URL
    Then  Click the create a new account button
    And Fill the all details "<firstName>" "<lastname>" "<day>" "<month>" "<year>" "<Gender>"
    Then click the signbtn

    Examples:
      | firstName | lastname | day | month | year | Gender |
      | Prema     | p        | 14  | 8     | 1974 | female |
      | Heymanth  | M        | 15  | 9     | 1984 | male   |
      | Afiya     | R        | 16  | 10    | 1994 | female |
      | Sree      | M        | 17  | 11    | 2004 | female |

