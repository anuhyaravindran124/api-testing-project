Feature: POST API Testing for creating posts

Scenario: Create post with valid body
Given I set the base URI
And I set valid request body
When I send POST request to "/posts"
Then I print the response

Scenario: Create post with empty body
Given I set the base URI
And I set empty request body
When I send POST request to "/posts"
Then I print the response

Scenario: Create post without title
Given I set the base URI
And I set request body without title
When I send POST request to "/posts"
Then I print the response

Scenario: Create post with invalid datatype
Given I set the base URI
And I set request body with invalid datatype
When I send POST request to "/posts"
Then I print the response

Scenario: Create post with very large data
Given I set the base URI
And I set request body with large data
When I send POST request to "/posts"
Then I print the response

Scenario: Create post without header
Given I set the base URI
And I set request body without header
When I send POST request to "/posts"
Then I print the response

Scenario: Send POST request to wrong endpoint
Given I set the base URI
And I set valid request body
When I send POST request to "/postss"
Then I print the response


