//package stepdefinitions;
//
//import io.cucumber.java.en.*;
//import io.restassured.RestAssured;
//import io.restassured.response.Response;
//import io.restassured.specification.RequestSpecification;
//
//import static org.junit.Assert.*;
//
//public class GetApiSteps {
//
//    RequestSpecification request;
//    Response response;
//
//    // Step 1: Set Base URI
//    @Given("I set the base URI for GET API")
//    public void setBaseURI() {
//
//        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
//        request = RestAssured.given();
//
//        System.out.println("Base URI: " + RestAssured.baseURI);
//    }
//
//    // Step 2: Set Query Parameter
//    @And("I set query parameter {string} to {string}")
//    public void setQueryParameter(String key, String value) {
//
//        request.queryParam(key, value);
//
//        System.out.println("Query Parameter: " + key + " = " + value);
//    }
//
//    // Step 3: Send GET Request
//    @When("I send GET request to {string}")
//    public void sendGETRequest(String endpoint) {
//
//        System.out.println("\nSending GET request to: " + endpoint);
//
//        response = request.get(endpoint);
//    }
//
//    // Step 4: Validate Status Code
//    @Then("the response status code should be {int}")
//    public void validateStatusCode(int expectedCode) {
//
//        int actualCode = response.getStatusCode();
//
//        System.out.println("Status Code: " + actualCode);
//
//        assertEquals(expectedCode, actualCode);
//    }
//
//    // Step 5: Print Response
//    @And("I print the response body")
//    public void printResponseBody() {
//
//        System.out.println("\nResponse Body:");
//
//        response.prettyPrint();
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
//public class GetApiSteps {
//
//    RequestSpecification request;
//    Response response;
//
//    @Given("I set the GET API base URI")
//    public void setBaseURI() {
//
//        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
//
//        request = RestAssured.given();
//
//        System.out.println("Base URI set: " + RestAssured.baseURI);
//    }
//
//    @And("I set query parameter userId as {int}")
//    public void setQueryParameter(int userId) {
//
//        request.queryParam("userId", userId);
//
//        System.out.println("Query Parameter userId: " + userId);
//    }
//
//    @When("I send GET request to {string}")
//    public void sendGetRequest(String endpoint) {
//
//        response = request.get(endpoint);
//
//        System.out.println("\nGET Request Sent to: " + endpoint);
//    }
//
//    @Then("the response status code should be {int}")
//    public void validateStatusCode(int expectedCode) {
//
//        int actualCode = response.getStatusCode();
//
//        System.out.println("Expected Status Code: " + expectedCode);
//        System.out.println("Actual Status Code: " + actualCode);
//
//        assertEquals(expectedCode, actualCode);
//    }
//
//    @And("I print the response body")
//    public void printResponseBody() {
//
//        System.out.println("\nResponse Body:");
//
//        response.prettyPrint();
//    }
//}

//package stepdefinitions;
//
//import io.cucumber.java.en.*;
//import io.restassured.RestAssured;
//import io.restassured.response.Response;
//import io.restassured.specification.RequestSpecification;
//import static org.hamcrest.Matchers.*;
//import static org.junit.Assert.*;
//
//import java.util.List;
//
//public class GetApiSteps {
//
//    private RequestSpecification request;
//    private Response response;
//
//    @Given("I want to check the status of {string}")
//    public void setBaseUrlDirectly(String url) {
//        // For scenarios where the full URL is provided
//        response = RestAssured.get(url);
//    }
//
//    @Given("the API is publicly accessible")
//    public void setupBaseURI() {
//        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
//        request = RestAssured.given();
//    }
//
//    @Given("I set a query parameter {string} to {string}")
//    @Given("I want to filter posts by {string} with value {string}")
//    public void setQueryParam(String key, String value) {
//        request.queryParam(key, value);
//    }
//
//    @Given("I set a custom header {string} to {string}")
//    @Given("I set the {string} header to {string}")
//    public void setHeader(String key, String value) {
//        request.header(key, value);
//    }
//
//    @When("I send a GET request to {string}")
//    public void sendGet(String endpoint) {
//        response = request.get(endpoint);
//    }
//
//    @When("I send a GET request to {string} with value {string}")
//    public void sendGetWithPath(String endpoint, String val) {
//        // Handles paths like /posts/{id}
//        response = request.pathParam("id", val).get(endpoint);
//    }
//
//    @Then("the response status code should be {int}")
//    @Then("I should get a status code of {int}")
//    public void verifyStatus(int code) {
//        response.then().statusCode(code);
//    }
//
//    // --- Data Type Validations ---
//    @And("the response should contain {string} as an Integer")
//    public void verifyIntType(String key) {
//        response.then().body(key, instanceOf(Integer.class));
//    }
//
//    @And("the response should contain {string} as a String")
//    public void verifyStringType(String key) {
//        response.then().body(key, instanceOf(String.class));
//    }
//
//    // --- Header Validations ---
//    @Then("the response header {string} should be {string}")
//    public void verifyHeader(String key, String val) {
//        // Use containsString to handle "application/json; charset=utf-8"
//        response.then().header(key, containsString(val));
//    }
//
//    @And("the {string} header should be greater than {int}")
//    public void verifyHeaderValue(String key, int minVal) {
//        String val = response.getHeader(key);
//        assertTrue(Integer.parseInt(val) > minVal);
//    }
//
//    // --- List and Value Validations ---
//    @And("the {string} in the response should be {int}")
//    public void verifyIdValue(String key, int expectedVal) {
//        response.then().body(key, equalTo(expectedVal));
//    }
//
//    @And("every post in the list should have {string} as {int}")
//    @And("all returned posts should belong to {string} {int}")
//    public void verifyAllItemsInList(String key, int expectedVal) {
//        response.then().body(key, everyItem(equalTo(expectedVal)));
//    }
//
//    @And("the response body should not be empty")
//    @And("the response should be a list of comments")
//    public void verifyNotEmpty() {
//        response.then().body("$", not(empty()));
//    }
//
//    @And("the response should contain total users with the name {string}")
//    public void countUsers(String name) {
//        List<String> names = response.jsonPath().getList("name");
//        System.out.println("Total users found: " + names.size());
//    }
//}