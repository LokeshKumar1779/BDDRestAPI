Feature: Google Maps Place API Management
  As an API consumer
  I want to manage locations on the server using Add, Get, Update, and Delete APIs
  So that I can maintain accurate location data for my application

  @AddPlace @Regression
  Scenario Outline: Add a new place and verify its details using GET
    Given a payload to add a new place with "<name>", "<language>", and "<address>"
    When a user calls "AddPlaceAPI" with "POST" request
    Then the API response status code should be 200
    And the "status" in the response body should be "OK"
    And the "scope" in the response body should be "APP"
    And I retrieve the "place_id" from the response
    And I verify that the place details retrieved using "GetPlaceAPI" match "<name>"

    Examples: 
      | name            | language  | address                   |
      | Frontline house | French-IN | 29, side layout, cohen 09 |

  #| BBFrontli house | French-IN | 30, side layout, cohen 09 |
  @UpdatePlace @Regression
  Scenario: Update an existing place address using PUT
    Given an existing "place_id" from the Add Place response
    And an update payload with address "90 Summer walk, USA"
    When a user calls "UpdatePlaceAPI" with "PUT" request
    Then the API response should confirm the update was successful
    And I verify the "address" is updated to "90 Summer walk, USA" when calling "GetPlaceAPI"

  @DeletePlace @Regression
  Scenario: Delete an existing place using DELETE
    Given a delete payload containing a valid "place_id"
    When a user calls "DeletePlaceAPI" with "DELETE" request
    Then the API response status code should be 200
    And the "status" in the response body should be "OK"
    And the place should no longer be retrievable via "GetPlaceAPI"
