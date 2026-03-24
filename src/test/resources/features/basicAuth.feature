Feature: Basic Authentication Testing

Scenario: Valid credentials
Given I set base URI
And I set Basic Auth username "admin" password "password"
When I send POST request
Then status code should be 200

Scenario: Wrong username
Given I set base URI
And I set Basic Auth username "wrong" password "password"
When I send POST request
Then status code should be 401

Scenario: Wrong password
Given I set base URI
And I set Basic Auth username "admin" password "wrong"
When I send POST request
Then status code should be 401

Scenario: Missing credentials
Given I set base URI
When I send POST request
Then status code should be 401

Scenario: Multiple failed attempts
Given I send wrong credentials 5 times
When I send POST request
Then account should be locked
And status code should be 403

