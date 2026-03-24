//token

Feature: Bearer Token Authentication Testing

#  Valid Token
Scenario: Valid token access
Given I set base URI
And I set Bearer token "valid_token_123"
When I send POST request
Then status code should be 200

#  Missing Token
Scenario: Missing token
Given I set base URI
When I send POST request
Then status code should be 401

#  Invalid Token
Scenario: Invalid token
Given I set base URI
And I set Bearer token "invalid_token"
When I send POST request
Then status code should be 401

#  Expired Token
Scenario: Expired token
Given I set base URI
And I set Bearer token "expired_token"
When I send POST request
Then status code should be 401

#  Malformed Token
Scenario: Malformed token format
Given I set base URI
And I set Bearer token "abc.def"
When I send POST request
Then status code should be 400

#  Token without Bearer keyword
Scenario: Token without Bearer prefix
Given I set base URI
And I set Authorization header without Bearer "valid_token_123"
When I send POST request
Then status code should be 401

#  Token reuse
Scenario: Reuse same token multiple times
Given I set base URI
And I set Bearer token "valid_token_123"
When I send POST request
And I send POST request
Then status code should be 200

