package RunnerClasses;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
    @CucumberOptions(
            features = "src/test/resources/featureFiles/homePage.feature",
            glue = {"stepDefinition","hooks"},
            plugin = {
                    "pretty",
                    "html:target/cucumber-report.html"
                    //"devUser.json:target/cucumber.devUser.json"
            },
            monochrome = true,
            tags = "@sai2"
    )
    public class localRunner extends AbstractTestNGCucumberTests {
        // No code needed here
    }

