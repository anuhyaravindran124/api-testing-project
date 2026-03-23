//package stepdefinitions;
//
//import io.cucumber.java.en.*;
//import io.restassured.RestAssured;
//import io.restassured.response.Response;
//import io.restassured.specification.RequestSpecification;
//
//public class PostApiSteps {
//
//    RequestSpecification request;
//    Response response;
//    String requestBody;
//
//    // Step 1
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
//    @And("I set valid request body")
//    public void validBody() {
//
//        requestBody = "{ \"title\":\"Test Post\", \"body\":\"Learning API\", \"userId\":1 }";
//
//        request.header("Content-Type", "application/json");
//        request.body(requestBody);
//
//        System.out.println("Request Body: " + requestBody);
//    }
//
//    // Empty Body
//    @And("I set empty request body")
//    public void emptyBody() {
//
//        request.header("Content-Type", "application/json");
//        request.body("{}");
//
//        System.out.println("Request Body: {}");
//    }
//
//    // Missing title
//    @And("I set request body without title")
//    public void bodyWithoutTitle() {
//
//        requestBody = "{ \"body\":\"API learning\", \"userId\":1 }";
//
//        request.header("Content-Type", "application/json");
//        request.body(requestBody);
//
//        System.out.println("Request Body: " + requestBody);
//    }
//
//    // Invalid datatype
//    @And("I set request body with invalid datatype")
//    public void invalidDatatype() {
//
//        requestBody = "{ \"title\":\"Test\", \"body\":\"API\", \"userId\":\"abc\" }";
//
//        request.header("Content-Type", "application/json");
//        request.body(requestBody);
//
//        System.out.println("Request Body: " + requestBody);
//    }
//
//    // Large data
//    @And("I set request body with large data")
//    public void largeData() {
//
//        String largeText = "A".repeat(1000);
//
//        requestBody = "{ \"title\":\""+largeText+"\", \"body\":\""+largeText+"\", \"userId\":1 }";
//
//        request.header("Content-Type", "application/json");
//        request.body(requestBody);
//
//        System.out.println("Large Request Body Sent");
//    }
//
//    // Body without header
//    @And("I set request body without header")
//    public void bodyWithoutHeader() {
//
//        requestBody = "{ \"title\":\"Test\", \"body\":\"API\", \"userId\":1 }";
//
//        request.body(requestBody);
//
//        System.out.println("Request Body (No Header): " + requestBody);
//    }
//
//    // Send POST
//    @When("I send POST request to {string}")
//    public void sendPostRequest(String endpoint) {
//
//        System.out.println("Sending POST request to: " + endpoint);
//
//        response = request.post(endpoint);
//    }
//
//    // Print response
//    @Then("I print the response")
//    public void printResponse() {
//
//        System.out.println("\n===== RESPONSE =====");
//
//        response.prettyPrint();
//
//        int statusCode = response.getStatusCode();
//
//        System.out.println("Status Code: " + statusCode);
//
//        System.out.println("===============================\n");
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
//public class PostApiSteps {
//
//    RequestSpecification request;
//    Response response;
//    String requestBody;
//
//    // Step 1: Set Base URI
//    @Given("I set the base URI")
//    public void setBaseURI() {
//
//        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
//        request = RestAssured.given();
//
//        System.out.println("Base URI set: " + RestAssured.baseURI);
//    }
//
//    // Step 2: Create Request Body
//    @And("I set the request body")
//    public void setRequestBody() {
//
//        requestBody = "{ \"title\":\"Test Post\", \"body\":\"Learning API\", \"userId\":1 }";
//
//        System.out.println("\nRequest Body:");
//        System.out.println(requestBody);
//
//        request.header("Content-Type", "application/json");
//        request.body(requestBody);
//        
//    }
//
//    // Step 3: Send POST Request
//    @When("I send POST request to {string}")
//    public void sendPostRequest(String endpoint) {
//
//        System.out.println("\nSending POST request to: " + endpoint);
//
//        response = request.post(endpoint);
//    }
//
//    // Step 4: Print Response + Validate Status
//    @Then("I print the response body")
//    public void printResponseBody() {
//
//        System.out.println("\n===== RESPONSE BODY =====");
//
//        response.prettyPrint();
//
//        int statusCode = response.getStatusCode();
//
//        System.out.println("\nStatus Code: " + statusCode);
//
//        // POST API usually returns 201 Created
//        assertEquals(201, statusCode);
//
//        System.out.println("\nPost Created Successfully ");
//    }
//    @And("I set request body without userId")
//    public void bodyWithoutUserId(){
//
//    requestBody = "{ \"title\":\"Test Post\", \"body\":\"Learning API\" }";
//
//    request.header("Content-Type","application/json");
//    request.body(requestBody);
//
//    }
//    @When("I send POST request without body to {string}")
//    public void postWithoutBody(String endpoint){
//
//        response = request.post(endpoint);
//    }
//}


//package stepdefinitions;
//
//import io.cucumber.java.en.*;
//import io.restassured.RestAssured;
//import io.restassured.response.Response;
//import io.restassured.specification.RequestSpecification;
//
//public class PostApiSteps {
//
//    RequestSpecification request;
//    Response response;
//    String requestBody;
//
//    @Given("I set the base URI")
//    public void setBaseURI() {
//
//        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
//        request = RestAssured.given();
//
//    }
//
//    @And("I set the request body")
//    public void setRequestBody() {
//
//        requestBody = "{ \"title\":\"Test Post\", \"body\":\"Learning API\", \"userId\":1 }";
//
//        System.out.println("Request Body:");
//        System.out.println(requestBody);
//
//        request.header("Content-Type", "application/json");
//        request.body(requestBody);
//
//    }
//
//    @When("I send POST request to {string}")
//    public void sendPostRequest(String endpoint) {
//
//        response = request.post(endpoint);
//
//    }
//
//    @Then("I print the response body")
//    public void printResponseBody() {
//
//        System.out.println("\nResponse Body:");
//
//        response.prettyPrint();
//
//    }
//}

//package stepdefinitions;
//
//import io.cucumber.java.en.*;
//import io.restassured.RestAssured;
//import io.restassured.response.Response;
//import io.restassured.specification.RequestSpecification;
//import static org.junit.Assert.*;
//
//public class PostApiSteps {
//
//    private RequestSpecification request;
//    private Response response;
//    private String requestBody;
//
//    @Given("I set the base URI for the (?:POST )?API")
//    public void setBaseURI() {
//        RestAssured.baseURI = "https://jsonplaceholder.typicode.com/posts";
//        request = RestAssured.given();
//    }
//
//    @And("I set the {string} header to {string}")
//    public void setHeader(String key, String value) {
//        request.header(key, value);
//    }
//
//    @And("I set the query parameter {string} to {string}")
//    public void setQueryParam(String key, String value) {
//        request.queryParam(key, value);
//    }
//
//    @And("I set the request body in JSON format:")
//    public void setBody(String body) {
//        this.requestBody = body;
//        request.body(requestBody);
//    }
//
//    @And("I set the valid JSON request body")
//    public void setValidBody() {
//        this.requestBody = "{ \"title\":\"Test\",\"body\":\"Learning API\",\"userId\":1 }";
//        request.body(requestBody);
//    }
//
//    
//    @When("I send a POST request to {string} with a valid body")
//    public void sendPostWithBody(String endpoint) {
//        setValidBody(); 
//        sendPost(endpoint); 
//    }
//
//    @When("I send a POST request to {string}")
//    public void sendPost(String endpoint) {
//        response = request.post(endpoint);
//        
//        System.out.println("\n API RESPONSE DETAILS ");
//        response.then().log().all(); 
//
//        System.out.println("\nFormatted JSON Body Response:");
//        response.prettyPrint(); 
//    }
//    
//
//    @Then("the response status code should be {int}")
//    public void verifyStatus(int code) {
//        assertEquals(code, response.getStatusCode());
//    }
//
//    @And("the response should confirm the content was created")
//    @And("the response body should contain {string}")
//    public void verifyBodyContains(String key) {
//        assertTrue(response.getBody().asString().contains(key));
//    }
//}
//
////package stepdefinitions;
////
////import io.cucumber.java.en.*;
////import io.restassured.RestAssured;
////import io.restassured.response.Response;
////import io.restassured.specification.RequestSpecification;
////import static org.junit.Assert.*;
////
////public class PostApiSteps {
////
////    // Class-level variables to share data between preparation and execution steps
////    private RequestSpecification request;
////    private Response response;
////    private String requestBody;
////
////    // 1. Setup - Handles both "POST API" and "API" phrasing to avoid DuplicateStepDefinitionException
////    @Given("I set the base URI for the (?:POST )?API")
////    public void setBaseURI() {
////        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
////        request = RestAssured.given();
////        System.out.println("Base URI set to: " + RestAssured.baseURI);
////    }
////
////    // 2. Configuration - Headers and Query Parameters
////    @And("I set the {string} header to {string}")
////    public void setHeader(String key, String value) {
////        request.header(key, value);
////        System.out.println("Header Added: " + key + " = " + value);
////    }
////
////    @And("I set a query parameter {string} to {string}")
////    public void setQueryParam(String key, String value) {
////        request.queryParam(key, value);
////        System.out.println("Query Param Added: " + key + " = " + value);
////    }
////
////    // 3. Body Handling - Dynamic (Capturing JSON from Feature File DocStrings)
////    @And("I set the request body in JSON format:")
////    public void setBody(String body) {
////        this.requestBody = body;
////        request.body(requestBody);
////        System.out.println("Request Body (Sent from Gherkin): \n" + requestBody);
////    }
////
////    // 4. Body Handling - Static (Hardcoded default for quick testing)
////    @And("I set the valid JSON request body")
////    public void setValidBody() {
////        this.requestBody = "{ \"title\":\"Test\",\"body\":\"Learning API\",\"userId\":1 }";
////        request.body(requestBody);
////        System.out.println("Request Body (Sent Hardcoded): \n" + requestBody);
////    }
////
////    // 5. Execution - The moment the request is sent and the response is captured
////    @When("I send a POST request to {string}")
////    public void sendPost(String endpoint) {
////        System.out.println("Sending POST request to: " + endpoint);
////        
////        // Triggers the API call
////        response = request.post(endpoint);
////        
////        // Logs everything (Status, Headers, Body) to the console
////        System.out.println("\n===== API RESPONSE DETAILS =====");
////        response.then().log().all(); 
////
////        // Prints the JSON in a pretty, indented format
////        System.out.println("\nFormatted JSON Body Response:");
////        response.prettyPrint(); 
////    }
////
////    // 6. Validation - Assertions to check if the test passed or failed
////    @Then("the response status code should be {int}")
////    public void verifyStatus(int code) {
////        int actualStatusCode = response.getStatusCode();
////        System.out.println("Expected: " + code + " | Actual: " + actualStatusCode);
////        assertEquals(code, actualStatusCode);
////    }
////
////    @And("the response should confirm the content was created")
////    public void verifyCreated() {
////        String resBody = response.getBody().asString();
////        // Verifying an ID was generated (Standard for JSONPlaceholder creation)
////        assertTrue("Response body missing 'id' key!", resBody.contains("id"));
////        System.out.println("Creation Success: 'id' found in response body.");
////    }
////
////    @And("the response body should contain {string}")
////    public void verifyBodyContains(String key) {
////        String resBody = response.getBody().asString();
////        assertTrue("Expected content [" + key + "] not found in response!", resBody.contains(key));
////    }
////}//package stepdefinitions;
//
////
////import io.cucumber.java.en.*;
////import io.restassured.RestAssured;
////import io.restassured.response.Response;
////import io.restassured.specification.RequestSpecification;
////
////import static org.junit.Assert.*;
////
////public class PostApiSteps {
////
////    RequestSpecification request;
////    Response response;
////    String requestBody;
////
////    // Set Base URI
////    @Given("I set the base URI for the POST API")
////    public void setBaseURI() {
////
////        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
////        request = RestAssured.given();
////
////        System.out.println("Base URI set to: " + RestAssured.baseURI);
////    }
////
////    @Given("I set the base URI for the API")
////    public void setBaseURIForAPI() {
////
////        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
////        request = RestAssured.given();
////
////        System.out.println("Base URI set to: " + RestAssured.baseURI);
////    }
////
////    // Set Header
////    @And("I set the {string} header to {string}")
////    public void setHeader(String key, String value) {
////
////        request.header(key, value);
////
////        System.out.println("Header Added: " + key + " = " + value);
////    }
////
////    // Set JSON Body
////    @And("I set the request body in JSON format:")
////    public void setBody(String body) {
////
////        requestBody = body;
////        request.body(requestBody);
////
////        System.out.println("Request Body:");
////        System.out.println(requestBody);
////    }
////
////    // Valid JSON Body
////    @And("I set the valid JSON request body")
////    public void setValidBody() {
////
////        requestBody = "{ \"title\":\"Test\",\"body\":\"Learning API\",\"userId\":1 }";
////
////        request.body(requestBody);
////
////        System.out.println("Request Body:");
////        System.out.println(requestBody);
////    }
////    
////    @When("I send a POST request to {string}")
////    public void sendPost(String endpoint) {
////        // This sends the request and IMMEDIATELY prints the full response to the console
////        response = request.post(endpoint);
////        
////        System.out.println("\n===== API RESPONSE DETAILS =====");
////        response.then().log().all(); 
////    }
////}
//
////package stepdefinitions;
////
////import io.cucumber.java.en.*;
////import io.restassured.RestAssured;
////import io.restassured.response.Response;
////import io.restassured.specification.RequestSpecification;
////import static org.junit.Assert.*;
////
////public class PostApiSteps {
////
////    RequestSpecification request;
////    Response response;
////    String requestBody;
////
////    @Given("I set the base URI for the (?:POST )?API")
////    public void setBaseURI() {
////        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
////        request = RestAssured.given();
////        System.out.println("Base URI set to: " + RestAssured.baseURI);
////    }
////
////    @And("I set the {string} header to {string}")
////    public void setHeader(String key, String value) {
////        request.header(key, value);
////        System.out.println("Header Added: " + key + " = " + value);
////    }
////
////    @And("I set the request body in JSON format:")
////    public void setBody(String body) {
////        requestBody = body;
////        request.body(requestBody);
////        System.out.println("Request Body (Sent):");
////        System.out.println(requestBody);
////    }
////
////    @And("I set the valid JSON request body")
////    public void setValidBody() {
////        requestBody = "{ \"title\":\"Test\",\"body\":\"Learning API\",\"userId\":1 }";
////        request.body(requestBody);
////        System.out.println("Request Body (Sent):");
////        System.out.println(requestBody);
////    }
////
////    @When("I send a POST request to {string}")
////    public void sendPost(String endpoint) {
////        // 1. Send the request and store the answer in the 'response' object
////        response = request.post(endpoint);
////        
////        // 2. Log the full response details (Status, Headers, Body)
////        System.out.println("\n===== API RESPONSE DETAILS =====");
////        response.then().log().all(); 
////
////        // 3. Optional: Use prettyPrint to see just the formatted JSON body
////        System.out.println("\nFormatted Response Body:");
////        response.prettyPrint(); 
////    }
////
////    @Then("the response status code should be {int}")
////    public void verifyStatus(int code) {
////        assertEquals(code, response.getStatusCode());
////    }
////}
//
////    // Query Parameter
////    @And("I set the query parameter {string} to {string}")
////    public void setQueryParam(String key, String value) {
////
////        request.queryParam(key, value);
////
////        System.out.println("Query Param Added: " + key + " = " + value);
////    }
////
////    // Send POST Request
////    @When("I send a POST request to {string}")
////    public void sendPost(String endpoint) {
////
////        System.out.println("Sending POST request to: " + endpoint);
////
////        response = request.body(requestBody).post(endpoint);
////
////        System.out.println("\n===== RESPONSE =====");
////
////        response.then().log().all();   // Prints full response
////    }
////
////    // Send POST with Body
////    @When("I send a POST request to {string} with a valid body")
////    public void sendPostWithBody(String endpoint) {
////
////        requestBody = "{ \"title\":\"Automation\",\"body\":\"API Testing\",\"userId\":1 }";
////
////        System.out.println("Request Body:");
////        System.out.println(requestBody);
////
////        response = request
////                .header("Content-Type", "application/json")
////                .body(requestBody)
////                .post(endpoint);
////
////        System.out.println("\n===== RESPONSE =====");
////
////        response.then().log().all();
////    }
////
////    // Validate Status Code
////    @Then("the response status code should be {int}")
////    public void verifyStatusCode(int code) {
////
////        int actualStatusCode = response.getStatusCode();
////
////        System.out.println("Expected Status Code: " + code);
////        System.out.println("Actual Status Code: " + actualStatusCode);
////
////        assertEquals(code, actualStatusCode);
////    }
////
////    // Validate Creation
////    @And("the response should confirm the content was created")
////    public void verifyCreated() {
////
////        String res = response.getBody().asString();
////
////        System.out.println("Response Body:");
////        System.out.println(res);
////
////        assertTrue(res.contains("id"));
////    }
////
////    // Validate Response Body Contains
////    @And("the response body should contain {string}")
////    public void verifyBodyContains(String key) {
////
////        String res = response.getBody().asString();
////
////        System.out.println("Checking if response contains: " + key);
////
////        assertTrue(res.contains(key));
////    }
////}