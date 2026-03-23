//package stepdefinitions;
//
//import io.cucumber.java.en.*;
//import io.restassured.RestAssured;
//import io.restassured.response.Response;
//import io.restassured.specification.RequestSpecification;
//
//import java.util.List;
//
//public class DeleteApiSteps {
//
//    RequestSpecification request;
//    Response response;
//
//    // Step 1 - Base URI
//    @Given("I set the base URI")
//    public void setBaseURI() {
//
//        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
//        request = RestAssured.given();
//
//        System.out.println("\n===== BASE URI SET =====");
//        System.out.println(RestAssured.baseURI);
//    }
//
//    // Step 2 - Normal DELETE
//    @When("I send DELETE request to {string}")
//    public void sendDeleteRequest(String endpoint) {
//
//        System.out.println("\nDeleting: " + endpoint);
//
//        response = request.delete(endpoint);
//    }
//
//    // Step 3 - DELETE without headers
//    @When("I send DELETE request to {string} without headers")
//    public void deleteWithoutHeaders(String endpoint) {
//
//        System.out.println("\nDeleting without headers: " + endpoint);
//
//        RequestSpecification req = RestAssured.given(); 
//        response = req.delete(endpoint);
//    }
//
//    // Step 4 - Delete by userId 
//    @When("I delete all posts with userId {int}")
//    public void deleteByUserId(int userId) {
//
//        System.out.println("\nFetching posts for userId: " + userId);
//
//        // Step 1: GET posts by userId
//        Response getResponse = request
//                .queryParam("userId", userId)
//                .get("/posts");
//
//        List<Integer> ids = getResponse.jsonPath().getList("id");
//
//        System.out.println("Post IDs to delete: " + ids);
//
//        // Step 2: Loop and delete each post
//        for (Integer id : ids) {
//
//            Response deleteRes = request.delete("/posts/" + id);
//
//            System.out.println("Deleted post ID: " + id +
//                    " | Status: " + deleteRes.getStatusCode());
//
//            response = deleteRes; 
//        }
//    }
//
//    // Step 5 - Validate status code
//    @Then("the delete status code should be {int}")
//    public void validateStatus(int expected) {
//
//        int actual = response.getStatusCode();
//
//        System.out.println("Expected: " + expected);
//        System.out.println("Actual: " + actual);
//    }
//
//    // Step 6 - Print response
//    @And("I print delete response")
//    public void printDeleteResponse() {
//
//        System.out.println("\n===== DELETE RESPONSE =====");
//
//        response.prettyPrint();
//
//        System.out.println("Status Code: " + response.getStatusCode());
//
//        System.out.println("==========================\n");
//    }
//}
//package stepdefinitions;
//
//import io.cucumber.java.en.*;
//import io.restassured.RestAssured;
//import io.restassured.response.Response;
//import io.restassured.specification.RequestSpecification;
//
//public class DeleteApiSteps {
//
//    RequestSpecification request;
//    Response response;
//
//    // Step 1 - Set Base URI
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
//    // Step 2 - Send DELETE request
//    @When("I send DELETE request to {string}")
//    public void sendDeleteRequest(String endpoint) {
//
//        System.out.println("Sending DELETE request to: " + endpoint);
//
//        response = request.delete(endpoint);
//    }
//
//    // Step 3 - Print response
//    @Then("I print delete response")
//    public void printDeleteResponse() {
//
//        System.out.println("\n===== DELETE RESPONSE =====");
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
//public class DeleteApiSteps {
//
//    RequestSpecification request;
//    Response response;
//    String requestBody;
//
//    // Base URI
//    @Given("I set the base URI for the {string} API")
//    public void setBaseURI(String method) {
//
//        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
//        request = RestAssured.given();
//
//        System.out.println("Base URI set for " + method + " API");
//    }
//
//    // Authenticated with credentials
//    @Given("I am authenticated with {string} credentials")
//    public void authenticatedUser(String role) {
//
//        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
//        request = RestAssured.given();
//
//        System.out.println("Authenticated as: " + role);
//    }
//
//    // Authenticated as user
//    @Given("I am authenticated as {string}")
//    public void authenticatedAsUser(String user) {
//
//        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
//        request = RestAssured.given();
//
//        System.out.println("Authenticated user: " + user);
//    }
//
//    // QA environment
//    @Given("I am using the {string} environment base URI")
//    public void setEnvironment(String env) {
//
//        if(env.equalsIgnoreCase("QA"))
//            RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
//
//        request = RestAssured.given();
//
//        System.out.println("Environment: " + env);
//    }
//
//    // Admin permissions
//    @Given("I have {string} delete permissions")
//    public void adminPermission(String role) {
//
//        System.out.println("User has delete permission: " + role);
//    }
//
//    // No headers
//    @Given("I do not set any headers for the DELETE request")
//    public void noHeaders() {
//
//        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
//        request = RestAssured.given();
//
//        System.out.println("No headers added");
//    }
//
//    // Set header
//    @Given("I set the {string} header to {string}")
//    public void setHeader(String key, String value) {
//
//        if(request == null)
//            request = RestAssured.given();
//
//        request.header(key, value);
//
//        System.out.println("Header added: " + key + " = " + value);
//    }
//
//    // Record already deleted
//    @Given("a record with ID {string} has already been deleted")
//    public void recordDeleted(String id) {
//
//        System.out.println("Record with ID " + id + " already deleted (simulation)");
//    }
//
//    // JSON body with extra fields
//    @Given("I set a JSON body containing extra fields")
//    public void setJsonBody() {
//
//        requestBody = "{ \"extraField\":\"test\" }";
//
//        request.body(requestBody);
//
//        System.out.println("Body set: " + requestBody);
//    }
//
//    // Bulk delete endpoint
//    @Given("I am targeting a {string} endpoint")
//    public void bulkEndpoint(String endpointType) {
//
//        System.out.println("Endpoint type: " + endpointType);
//    }
//
//    // Empty JSON body
//    @Given("I send an empty JSON body {string}")
//    public void emptyBody(String body) {
//
//        requestBody = body;
//        request.body(requestBody);
//
//        System.out.println("Empty body sent: " + body);
//    }
//
//    // Delete request
//    @When("I send a DELETE request to {string}")
//    public void sendDeleteRequest(String endpoint) {
//
//        if(request == null)
//            request = RestAssured.given();
//
//        response = request.body(requestBody).delete(endpoint);
//
//        System.out.println("\n===== RESPONSE =====");
//        response.then().log().all();
//    }
//
//    // Delete record owned by other user
//    @When("I send a DELETE request to a record owned by {string}")
//    public void deleteOtherUserRecord(String owner) {
//
//        String endpoint = "/posts/1";
//
//        response = request.delete(endpoint);
//
//        System.out.println("Attempting delete record owned by: " + owner);
//
//        System.out.println("\n===== RESPONSE =====");
//        response.then().log().all();
//    }
//
//    // Status code validation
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
//    // Error message validation
//    @And("the error message should be {string}")
//    public void validateErrorMessage(String message) {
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
//    public void responseMessage(String message) {
//
//        String body = response.getBody().asString();
//
//        assertTrue(body.contains(message));
//    }
//
//    @And("the message should indicate {string}")
//    public void messageIndicate(String message) {
//
//        String body = response.getBody().asString();
//
//        assertTrue(body.contains(message));
//    }
//
//    @And("the message should be {string}")
//    public void messageShouldBe(String message) {
//
//        String body = response.getBody().asString();
//
//        assertTrue(body.contains(message));
//    }
//
//    @And("the response should confirm the record was removed")
//    public void confirmDelete() {
//
//        System.out.println("Record removal confirmed (simulation)");
//    }
//
//    @And("the server should ignore the provided body")
//    public void ignoreBody() {
//
//        System.out.println("Server ignored the body (simulation)");
//    }
//}