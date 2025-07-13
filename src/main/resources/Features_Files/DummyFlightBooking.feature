Feature:

@DummyT2

Scenario Outline: Booking a One Way flight ticket.
  Given I navigate to Dummy flight booking website
  Then the Dummy Flight page is displayed sucessfully
  And  I fill in "<FirstName>" and "<LastName>"
  When select date of birth details: "<DayOfBirth>", "<MonthOfBirth>" and "<YearOfBirth>" as follows
  And I scroll my window down
  When I click on radio button options of sex
  And I click One way as trip type
  And  I fill in my "<CityOfOrigin>" and "<CityOfDestination>"
  And I select Departure date: "<DeptDay>", "<DepMonth>" and "<DepYear>" as follows
  And I choose the "<Purpose>" of dummy ticket
  And I scroll my window down
  And I click on option radio to receive the dummy ticket
  And I scroll my window down
  And I fill the Billing details: "<PhoneNum>", "<Email>", "<Country>", "<Street>", "<Town>" and "<County>"

    Examples:
      | FirstName | LastName | DayOfBirth | MonthOfBirth | YearOfBirth | CityOfOrigin | CityOfDestination | Purpose                   | DeptDay | DepMonth | DepYear | PhoneNum    | Email             | Country | Street          | Town     | County |
      | Solomon   | Odele    | 20         | May          | 1987        | Dublin       | Cork              | Expedite passport renewal | 15      | Jul      | 2025    | 08996745234 | odexsol@gmail.com | Ireland | 12 Belfry Green | Citywest | Dublin |
      | Mike      | Smith    | 11         | Jun          | 1979        | Cavan        | Limrick           | Visa application          | 10      | Aug      | 2025    | 08996745234 | odexsol@gmail.com | Poland | 11 Belfry Green | Citywest | Cork   |
      | Dan       | Cole     | 25         | Jan          | 1962        | Galway       | Cork              | Visa extension            | 15      | Sep      | 2025    | 08996745234 | odexsol@gmail.com | Canada | 2 Belfry Green  | Citywest | Kerry  |



  @DummyT2
  Scenario Outline: Booking a One Way flight ticket.
    Given I navigate to Dummy flight booking website
#    Then the Dummy Flight page is displayed sucessfully
    And  I fill in "<FirstName>" and "<LastName>"
    When select date of birth details: "<DayOfBirth>", "<MonthOfBirth>" and "<YearOfBirth>" as follows
    And I scroll my window down
    When I click on radio button options of sex
    And I click return ticket as trip type
    And  I fill in my "<CityOfOrigin>" and "<CityOfDestination>"
    And I select Departure date: "<DeptDay>", "<DepMonth>" and "<DepYear>" as follows
    And I select Return date: "<RtnDay>", "<RtnMonth>", "<RtnYear>" as follows
    And I choose the "<Purpose>" of dummy ticket
    And I scroll my window down
    And I click on option radio to receive the dummy ticket
    And I scroll my window down
    And I fill the Billing details: "<PhoneNum>", "<Email>", "<Country>", "<Street>", "<Town>" and "<County>"

    Examples:
      | FirstName | LastName | DayOfBirth | MonthOfBirth | YearOfBirth | CityOfOrigin | CityOfDestination | Purpose                   | DeptDay | DepMonth | DepYear | RtnDay | RtnMonth | RtnYear | PhoneNum    | Email             | Country | Street          | Town     | County |
      | Solomon   | Odele    | 20         | May          | 1987        | Dublin       | Cork              | Expedite passport renewal | 15      | Jul      | 2025    | 28      | Dec       | 2025     | 08996745234 | odexsol@gmail.com | Ireland | 12 Belfry Green | Citywest | Dublin |


  @DummyT3
  Scenario Outline: Booking a One Way flight ticket.
    Given I navigate to Dummy flight booking website
#    And I click on Dummy return ticket option
#    Then the Dummy Flight page is displayed sucessfully
    And  I fill in "<FirstName>" and "<LastName>"
    When select date of birth details: "<DayOfBirth>", "<MonthOfBirth>" and "<YearOfBirth>" as follows
    And I scroll my window down
    When I click on radio button options of sex
    And I click return ticket as trip type
    And  I fill in my "<CityOfOrigin>" and "<CityOfDestination>"
    And I select Departure date: "<DeptDay>", "<DepMonth>" and "<DepYear>" as follows
    And I select Return date: "<RtnDay>", "<RtnMonth>", "<RtnYear>" as follows
    And I choose the "<Purpose>" of dummy ticket
    And I scroll my window down
    And I click on option radio to receive the dummy ticket
    And I scroll my window down
    And I fill the Billing details: "<PhoneNum>", "<Email>", "<Country>", "<Street>", "<Town>", "<County>" and "<Postcode>"
    And I click on credit card payment option
    And I fill all the payments details as follows "<CvvNumber>", "<ExpDate>" and "<CvvCode>",

    Examples:
      | FirstName | LastName | DayOfBirth | MonthOfBirth | YearOfBirth | CityOfOrigin | CityOfDestination | Purpose          | DeptDay | DepMonth | DepYear | RtnDay | RtnMonth | RtnYear | PhoneNum    | Email             | Country | Street          | Town     | County | Postcode | CvvNumber        | ExpDate | CvvCode |
      | Solomon   | Odele    | 20         | May          | 1987        | Dublin       | Cork              | Visa Application | 15      | Jul      | 2025    | 28     | Dec      | 2025    | 08996745234 | odexsol@gmail.com | Ireland | 12 Belfry Green | Citywest | Dublin | k32      | 4319780956780098 | 09 27   | 008     |

