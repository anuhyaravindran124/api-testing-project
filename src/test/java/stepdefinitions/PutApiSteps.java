//package stepdefinitions;
//
//import io.cucumber.java.en.*;
//import io.restassured.RestAssured;
//import io.restassured.response.Response;
//import io.restassured.specification.RequestSpecification;
//
//public class PutApiSteps {
//
//    RequestSpecification request;
//    Response response;
//    String requestBody;
//
//    // Base URI
//    @Given("I set the base URI")
//    public void setBaseURI() {
//
//        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
//        request = RestAssured.given();
//
//        System.out.println("\n===============================");
//        System.out.println("Base URI: " + RestAssured.baseURI);
//    }
//
//    // Valid Body
//    @And("I set valid PUT request body")
//    public void validPutBody() {
//
//        requestBody = "{ \"id\":1, \"title\":\"Updated Post\", \"body\":\"Updated Content\", \"userId\":1 }";
//
//        request.header("Content-Type","application/json");
//        request.body(requestBody);
//
//        System.out.println("Request Body: " + requestBody);
//    }
//
//    // Empty body
//    @And("I set empty PUT request body")
//    public void emptyPutBody(){
//
//        request.header("Content-Type","application/json");
//        request.body("{}");
//
//        System.out.println("Request Body: {}");
//    }
//
//    // Missing title
//    @And("I set PUT body without title")
//    public void putBodyWithoutTitle(){
//
//        requestBody = "{ \"body\":\"Updated Content\", \"userId\":1 }";
//
//        request.header("Content-Type","application/json");
//        request.body(requestBody);
//
//        System.out.println("Body without title");
//    }
//
//    // Invalid datatype
//    @And("I set PUT body with invalid datatype")
//    public void invalidDatatype(){
//
//        requestBody = "{ \"id\":1, \"title\":\"Test\", \"body\":\"API\", \"userId\":\"abc\" }";
//
//        request.header("Content-Type","application/json");
//        request.body(requestBody);
//
//        System.out.println("Invalid datatype body");
//    }
//
//    // Large body
//    @And("I set PUT body with large data")
//    public void largeBody(){
//
//        String largeText = "A".repeat(1000);
//
//        requestBody = "{ \"id\":1, \"title\":\""+largeText+"\", \"body\":\""+largeText+"\", \"userId\":1 }";
//
//        request.header("Content-Type","application/json");
//        request.body(requestBody);
//
//        System.out.println("Large data body sent");
//    }
//
//    // Body without header
//    @And("I set PUT body without header")
//    public void bodyWithoutHeader(){
//
//        requestBody = "{ \"id\":1, \"title\":\"Test\", \"body\":\"API\", \"userId\":1 }";
//
//        request.body(requestBody);
//
//        System.out.println("Body without header");
//    }
//
//    // Send PUT request
//    @When("I send PUT request to {string}")
//    public void sendPutRequest(String endpoint){
//
//        System.out.println("Sending PUT request to: " + endpoint);
//
//        response = request.put(endpoint);
//    }
//
//    // Print response
//    @Then("I print the response")
//    public void printResponse(){
//
//        System.out.println("\n===== RESPONSE =====");
//
//        response.prettyPrint();
//
//        int statusCode = response.getStatusCode();
//
//        System.out.println("Status Code: " + statusCode);
//
//        System.out.println("===============================");
//    }
//}


//1️ Set Base URI
//2️ GET existing post
//3️ Save old title
//4️ Prepare new title
//5️ Add JSON body
//6️ Send PUT request
//7️ Validate status code
//8️ Verify title updated
//package stepdefinitions;
//
//import io.cucumber.java.en.*;
//import io.restassured.RestAssured;
//import io.restassured.response.Response;
//import io.restassured.specification.RequestSpecification;
//
//import static org.junit.Assert.*;
//
//public class PutApiSteps {
//
//    RequestSpecification request;
//    Response response;
//
//    String oldTitle;
//    String newTitle;
//
//    // Step 1: Set Base URI
//    @Given("I set the base URI for PUT API")
//    public void setBaseURI() {
//
//        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
//        request = RestAssured.given();
//
//        System.out.println("Base URI: " + RestAssured.baseURI);
//    }
//
//    // Step 2: Get existing post
//    @And("I fetch the existing post with id {string}")
//    public void fetchExistingPost(String id) {
//
//        Response getResponse = request.get("/posts/" + id);
//
//        oldTitle = getResponse.jsonPath().getString("title");
//
//        System.out.println("\nOld Title: " + oldTitle);
//    }
//
//    // Step 3: Set new title
//    @When("I update the title to {string}")
//    public void updateTitle(String title) {
//
//        newTitle = title;
//
//        String requestBody =
//                "{ \"title\":\"" + newTitle + "\" }";
//
//        request.header("Content-Type", "application/json");
//        request.body(requestBody);
//
//        System.out.println("\nNew Title to Update: " + newTitle);
//    }
//
//    // Step 4: Send PUT request
//    @And("I send PUT request to {string}")
//    public void sendPutRequest(String endpoint) {
//
//        response = request.put(endpoint);
//    }
//
//    // Step 5: Validate status code
//    @Then("the response status code should be {int}")
//    public void validateStatusCode(int expectedCode) {
//
//        int actualCode = response.getStatusCode();
//
//        System.out.println("\nStatus Code: " + actualCode);
//
//        assertEquals(expectedCode, actualCode);
//    }
//
//    // Step 6: Print change details
//    @And("I print the title change details")
//    public void printTitleChangeDetails() {
//
//        String updatedTitle = response.jsonPath().getString("title");
//
//        System.out.println("\n===== TITLE CHANGE DETAILS =====");
//
//        System.out.println("Field Updated : title");
//        System.out.println("Old Value     : " + oldTitle);
//        System.out.println("New Value     : " + updatedTitle);
//
//        assertEquals(newTitle, updatedTitle);
//    }
//}
//package stepdefinitions;
//
//import io.cucumber.java.en.*;
//import io.restassured.RestAssured;
//import io.restassured.response.Response;
//import io.restassured.specification.RequestSpecification;
//
//import static org.junit.Assert.*;
//
//public class PutApiSteps {
//
//    RequestSpecification request;
//    Response response;
//    String requestBody;
//
//    // Resource exists
//    @Given("I have a resource at {string}")
//    public void resourceExists(String endpoint) {
//
//        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
//        request = RestAssured.given();
//
//        System.out.println("Base URI: " + RestAssured.baseURI);
//        System.out.println("Resource endpoint: " + endpoint);
//    }
//
//    // Login as role
//    @Given("I am logged in as a {string} user")
//    public void loginUser(String role) {
//
//        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
//        request = RestAssured.given();
//
//        System.out.println("User logged in as: " + role);
//    }
//
//    // Authenticated user
//    @Given("I am authenticated as {string}")
//    public void authenticatedUser(String user) {
//
//        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
//        request = RestAssured.given();
//
//        System.out.println("Authenticated user: " + user);
//    }
//
//    // Set header
//    @Given("I set the {string} header to {string}")
//    public void setHeader(String key, String value) {
//
//        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
//
//        if(request == null){
//            request = RestAssured.given();
//        }
//
//        request.header(key, value);
//
//        System.out.println("Header added: " + key + " = " + value);
//    }
//
//    // Set updated body
//    @And("I set the request body with updated information")
//    public void setUpdatedBody() {
//
//        requestBody =
//                "{ \"title\":\"Updated Title\",\"body\":\"Updated Content\",\"userId\":1 }";
//
//        request.body(requestBody);
//
//        System.out.println("Request Body:");
//        System.out.println(requestBody);
//    }
//
//    // PUT request with body
//    @When("I send a PUT request to {string} with a valid body")
//    public void sendPutValidBody(String endpoint) {
//
//        requestBody =
//                "{ \"title\":\"Updated\",\"body\":\"Testing PUT\",\"userId\":1 }";
//
//        response = request
//                .header("Content-Type","application/json")
//                .body(requestBody)
//                .put(endpoint);
//
//        System.out.println("\n===== RESPONSE =====");
//        response.then().log().all();
//    }
//
//    // PUT update admin resource
//    @When("I send a PUT request to update an {string} resource at {string}")
//    public void updateAdminResource(String role, String endpoint) {
//
//        requestBody =
//                "{ \"title\":\"Admin Update\",\"body\":\"Testing\",\"userId\":1 }";
//
//        response = request
//                .header("Content-Type","application/json")
//                .body(requestBody)
//                .put(endpoint);
//
//        System.out.println("\n===== RESPONSE =====");
//        response.then().log().all();
//    }
//
//    // PUT update other user's resource
//    @When("I send a PUT request to update a resource belonging to {string}")
//    public void updateOtherUserResource(String user) {
//
//        String endpoint = "/posts/1";
//
//        requestBody =
//                "{ \"title\":\"Ownership Test\",\"body\":\"Testing\",\"userId\":1 }";
//
//        response = request
//                .header("Content-Type","application/json")
//                .body(requestBody)
//                .put(endpoint);
//
//        System.out.println("\n===== RESPONSE =====");
//        response.then().log().all();
//    }
//
//    // Simple PUT
//    @When("I send a PUT request to {string}")
//    public void sendPutRequest(String endpoint) {
//
//        response = request.body(requestBody).put(endpoint);
//
//        System.out.println("\n===== RESPONSE =====");
//        response.then().log().all();
//    }
//
//    // Status code validation
//    @Then("the response status code should be {int}")
//    public void verifyStatusCode(int expectedCode) {
//
//        int actualCode = response.getStatusCode();
//
//        System.out.println("Expected Status Code: " + expectedCode);
//        System.out.println("Actual Status Code: " + actualCode);
//
//        assertEquals(expectedCode, actualCode);
//    }
//
//    // Error validation
//    @And("the error body should contain {string}")
//    public void verifyErrorBody(String message) {
//
//        String body = response.getBody().asString();
//
//        System.out.println("Response Body:");
//        System.out.println(body);
//
//        assertTrue(body.contains(message));
//    }
//
//    @And("the response message should be {string}")
//    public void verifyMessage(String message) {
//
//        String body = response.getBody().asString();
//
//        assertTrue(body.contains(message));
//    }
//
//    @And("the response body should mention {string}")
//    public void verifyOwnership(String message) {
//
//        String body = response.getBody().asString();
//
//        assertTrue(body.contains(message));
//    }
//}