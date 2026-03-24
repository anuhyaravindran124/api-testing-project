package runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)

@CucumberOptions(
        features = "src/test/resources/features/basicAuth.feature",
        glue = {"stepdefinitions"},
        dryRun = true,
        plugin = {"pretty"},
        monochrome = true
)

public class TestRunner {

}
//package runner;
//
//import org.junit.runner.RunWith;
//
//import io.cucumber.junit.Cucumber;
//import io.cucumber.junit.CucumberOptions;
//
//@RunWith(Cucumber.class)
//
//@CucumberOptions(
//
//        features = "src/test/resources/features/postAPI.feature",
//        glue = {"stepdefinitions"},
//        tags = "@Focus",
//        plugin = {
//                "pretty",
//                "html:target/cucumber-report.html"
//        },
//        monochrome = true
//)
//
//public class TestRunner {
//
//}
//
