
package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"stepDefinitions"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/html-report",
                "json:target/json-report/Cucumber.json",
                "junit:target/xml-report/Cucumber.xml"
        },
        monochrome = true,
        tags="@e2e"
)
public class TestRunner extends AbstractTestNGCucumberTests {
}