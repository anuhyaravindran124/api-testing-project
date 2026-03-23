Feature: Get Posts API

Scenario: Get all posts
Given I set the base URI for GET API
When I send GET request to "/posts"
Then the response status code should be 200
And I print the response body


Scenario: Get posts by userId
Given I set the base URI for GET API
And I set query parameter "userId" to "1"
When I send GET request to "/posts"
Then the response status code should be 200
And I print the response body