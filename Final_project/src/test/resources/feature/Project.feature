Feature: UrbanLadder Application

  Scenario: Validate end to end flow
    
    Given user searches for "Bookshelves"
    When user selects open storage type
    And user applies price filter
    And user prints first three products
    And user prints furnishing submenu options
    Then user completes gift card flow with invalid email