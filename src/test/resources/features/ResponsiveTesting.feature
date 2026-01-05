Feature: Responsive Testing for Amazon/Flipkart

  @Responsive
  Scenario Outline: Validate responsive UI and cart workflow on multiple devices
    Given I launch the application on "<device>" with width "<width>" and height "<height>"
    Then header should be visible
    And logo should not be cut or overlapped
    When I search for "Iphone 17 pro"
    And I add a product to the cart
    Then I checkout the cart
    And close the window

    Examples:
      | device  | width | height |
      | desktop | 1366  | 768    |
      | tablet  | 900     | 1024   |
      | mobile  | 390   | 844    |