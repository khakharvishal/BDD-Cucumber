package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features/CreateAnAccount.feature",
    glue = {"stepdefinition", "AppHooks"},
    plugin = {
        "pretty",
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
    }
)
public class CreateAccountFeatureRunner extends AbstractTestNGCucumberTests {
}