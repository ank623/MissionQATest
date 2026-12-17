package mission;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.TestNGCucumberRunner;


@CucumberOptions(
    features = "src/test/resources/features",
    glue = "mission",
    tags = "not @ignore",
    plugin = {
        "pretty",
        "html:test-output/cucumber-reports/cucumber-pretty",
        "json:test-output/cucumber-reports/CucumberTestReport.json",
        "rerun:test-output/cucumber-reports/rerun.txt"
    },
    monochrome = true
)

public class RunnerTest extends AbstractTestNGCucumberTests {
// No additional methods are needed; AbstractTestNGCucumberTests handles everything
}
