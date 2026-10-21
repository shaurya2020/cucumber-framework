package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features",
    glue = {"steps", "hooks"},
    tags = "@login",
    plugin = {"pretty","html:target/report.html"}
)


public class RunnerTest extends AbstractTestNGCucumberTests{
	
}
