And I set header "Content-Type" to "application/json"
And I set header "Authorization" to "Bearer token123"
And I set header "X-User-Id" to "123"
# content type
Scenario: Valid request
Given I set base URI
And I set header "Content-Type" to "application/json"
And I set valid JSON body
When I send POST request
Then status code should be 201

#negitive case
Scenario: Missing Content-Type
Given I set base URI
When I send POST request
Then status code should be 400
#wrong 
Scenario: Invalid Content-Type
Given I set base URI
And I set header "Content-Type" to "text/plain"
When I send POST request
Then status code should be 415

// request.header("Content-Type", "application/json");
//request.header("Authorization", "Bearer token123");
//request.header("X-User-Id", "123");