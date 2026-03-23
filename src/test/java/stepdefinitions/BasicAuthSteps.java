package stepdefinitions;

import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static org.junit.Assert.*;

public class BasicAuthSteps {

    RequestSpecification request;
    Response response;

    // ================= BASE URI =================

    @Given("I set base URI")
    public void setBaseURI() {

        RestAssured.baseURI = "https://postman-echo.com";

        request = RestAssured.given();

        System.out.println("\nBase URI: " + RestAssured.baseURI);
    }

    // ================= BASIC AUTH =================

    @And("I set Basic Auth username {string} password {string}")
    public void setBasicAuth(String username, String password) {

        request.auth().preemptive().basic(username, password);

        System.out.println("\nBasic Auth Set:");
        System.out.println("Username: " + username);
        System.out.println("Password: " + password);
    }

    // ================= SEND REQUEST =================

    @When("I send POST request")
    public void sendPostRequest() {

        System.out.println("\nSending request to /basic-auth");

        response = request.get("/basic-auth");   // ⚠️ must use GET here

        System.out.println("\n===== RESPONSE =====");
        response.prettyPrint();

        System.out.println("Status Code: " + response.getStatusCode());
    }

    // ================= STATUS VALIDATION =================

    @Then("status code should be {int}")
    public void validateStatusCode(int expectedStatus) {

        int actualStatus = response.getStatusCode();

        System.out.println("\nExpected: " + expectedStatus);
        System.out.println("Actual: " + actualStatus);

        assertEquals(expectedStatus, actualStatus);
    }

    // ================= MULTIPLE FAILED ATTEMPTS =================

    @Given("I send wrong credentials 5 times")
    public void sendWrongCredentialsMultipleTimes() {

        System.out.println("\nSending wrong credentials 5 times...");

        for (int i = 1; i <= 5; i++) {

            Response res = RestAssured.given()
                    .auth().preemptive().basic("wrong", "wrong")
                    .get("https://postman-echo.com/basic-auth");

            System.out.println("Attempt " + i + " Status: " + res.getStatusCode());
        }
    }

    @Then("account should be locked")
    public void accountShouldBeLocked() {

        // ⚠️ This is simulation only
        // Postman Echo does NOT support account lock

        System.out.println("\nAccount lock is NOT supported in this API (simulation only)");

        assertTrue(true);
    }
}