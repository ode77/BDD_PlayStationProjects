@Sony
Feature:


  Scenario Outline:
    Given I navigate to playstation website "https://store.playstation.com/"
#   Given I navigate to playstation website
    And I click on searchIcon button
    When I search for "<Products>" on searchBox field and I click enter
    Then Product page search URL is displayed successful
    And I click on the first result product
    Then validate the product details

    Examples:
      | Products             |
      | Marvel’s Spider-Man: |
      | EA SPORTS FC™ 25     |
      | Ready or Not         |
