package TestRunner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/feature",
    glue = "stepdefinitions",
    plugin = {
        "pretty","html:target/TestProReport.html"
    },
    monochrome = true
)
public class testRunner extends AbstractTestNGCucumberTests {
}