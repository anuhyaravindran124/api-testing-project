Feature: DELETE API Testing for posts

Scenario: Delete post with valid ID
Given I set the base URI
When I send DELETE request to "/posts/1"
Then the delete status code should be 200
And I print delete response

Scenario: Delete post with non existing ID
Given I set the base URI
When I send DELETE request to "/posts/9999"
Then the delete status code should be 200
And I print delete response

Scenario: Delete post without headers
Given I set the base URI
When I send DELETE request to "/posts/2" without headers
Then I print delete response

Scenario: Delete post with invalid ID
Given I set the base URI
When I send DELETE request to "/posts/abc"
Then I print delete response

Scenario: Delete same post twice
Given I set the base URI
When I send DELETE request to "/posts/3"
And I send DELETE request to "/posts/3"
Then I print delete response

Scenario: Delete posts by userIdok,


Given I set the base URI
When I delete all posts with userId 1
Then I print delete response