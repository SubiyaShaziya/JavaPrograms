package TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features", // Path to feature files
        glue = "StepDefinition", // Path to step definitions package
        plugin = {
                "pretty",
                "html:target/cucumber-reports.html", // Generates HTML report
                "json:target/cucumber-reports.json"  // Generates JSON report
        },
        monochrome = true // Display readable console output
)
public class Testrunner extends AbstractTestNGCucumberTests {

    // This class acts as the entry point for test execution
}
