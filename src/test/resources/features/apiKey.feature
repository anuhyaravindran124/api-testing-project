Scenario: API Key valid
Given I set base URI
And I set API key "12345"
When I send GET request to "/data"
Then status code should be 200