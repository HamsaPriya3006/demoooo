Feature: Flipkart mobile purchase and video validation

  Scenario: Search mobile, add to cart and watch YouTube video
    Given user launches Flipkart website
    When user searches for mobiles
    And user selects first mobile and adds to cart
    And user takes screenshot
    And user clicks YouTube link
    Then user plays the video completely