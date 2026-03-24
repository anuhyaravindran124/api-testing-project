#none
When I send GET request to "/posts"

#raw
And I set raw JSON body

#form-data
And I upload file "image.jpg"
Scenario: Upload image
Given I set base URI
And I upload file "image.jpg"
When I send POST request
Then status code should be 200

#x-www-form-urlencoded
And I send form data "username" "admin"

#binary

#GraphQL
