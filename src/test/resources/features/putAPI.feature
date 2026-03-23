Feature: PUT API Testing for updating posts

Scenario: Update post with valid data
Given I set the base URI
And I set valid PUT request body
When I send PUT request to "/posts/1"
Then I print the response

Scenario: Update post with empty body
Given I set the base URI
And I set empty PUT request body
When I send PUT request to "/posts/1"
Then I print the response

Scenario: Update post without title
Given I set the base URI
And I set PUT body without title
When I send PUT request to "/posts/1"
Then I print the response

Scenario: Update post with invalid datatype
Given I set the base URI
And I set PUT body with invalid datatype
When I send PUT request to "/posts/1"
Then I print the response

Scenario: Update post with very large data
Given I set the base URI
And I set PUT body with large data
When I send PUT request to "/posts/1"
Then I print the response

Scenario: Update post without header
Given I set the base URI
And I set PUT body without header
When I send PUT request to "/posts/1"
Then I print the response

Scenario: Update post with invalid ID
Given I set the base URI
And I set valid PUT request body
When I send PUT request to "/posts/9999"
Then I print the response

Scenario: Update post with negative ID
Given I set the base URI
And I set valid PUT request body
When I send PUT request to "/posts/-1"
Then I print the response

Scenario: Update post with special characters ID
Given I set the base URI
And I set valid PUT request body
When I send PUT request to "/posts/abc"
Then I print the response

Scenario: Update post to wrong endpoint
Given I set the base URI
And I set valid PUT request body
When I send PUT request to "/postss/1"
Then I print the response