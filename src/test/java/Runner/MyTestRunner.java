package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"stepdefinition","AppHooks"},
        plugin = {
                "pretty",
                "html:target/cucumber-report.html",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        }
        //tags="not @smoke"
)
public class MyTestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = true)   // 🔥 THIS enables parallel execution
    public Object[][] scenarios() {
        return super.scenarios();
    }
}