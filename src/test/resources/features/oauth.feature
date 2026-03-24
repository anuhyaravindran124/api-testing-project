Feature: OAuth2 Authentication

Scenario: Valid OAuth2 token
Given I set base URI
And I set Bearer token "valid_token_123"
When I send GET request to "/protected"
Then status code should be 200

Scenario: Missing token
Given I set base URI
When I send GET request to "/protected"
Then status code should be 401

Scenario: Invalid token
Given I set base URI
And I set Bearer token "wrong_token"
When I send GET request to "/protected"
Then status code should be 401

