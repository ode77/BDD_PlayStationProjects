
Feature: Automate ItLearn360 website using page object model

@IT360
Scenario Outline: Booking a One Way flight ticket.
  Given I navigate to ItLearn360 website
  Then the ItLearn360 page is displayed sucessfully
  And I click on get started button
  And I click on Subcribe to Software Testing Academy button
  Then Registered User/New Users page is display
  And I click on New users radio button options
  And I fill all the required details as follows: "<Username>", "<E-mail>", "<Password>", "<FirstName>", "<LastName>", "<ContactNumber>" and "<Country>"
  And I click on Register Button
  Then account is register successful
  Examples:
    | Username | E-mail | Password | FirstName | LastName | ContactNumber | Country |
    | Solo77 | odexsolo7@gmail.com | Yahoo77 | Sheyi | Odele | 0899675434 | Ireland |



