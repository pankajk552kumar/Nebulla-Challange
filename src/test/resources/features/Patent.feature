
@tag
Feature: Patent search and date difference calculation

  @TC01
  Scenario: Caluclate date difference for the first patent
    Given I navigate to Pat-Informed
    When I search for a patent with "<Keyword>"
    And I click on the first patent result
    Then I extract Filing, Publication and Grant dates
    And I calculate and Verify the date differences  

  Examples:
  |Keyword|
  |paracetamol|
