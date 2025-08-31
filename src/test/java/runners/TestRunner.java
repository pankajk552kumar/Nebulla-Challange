package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = {"src\\test\\resources\\features\\Patent.feature"},
		tags = "@TC01",
		glue = {"stepDefinitions", "hooks"},
		plugin = {"pretty", "html:target/cucumber-report.html"},
		monochrome = true,
		dryRun = false
		)

public class TestRunner extends AbstractTestNGCucumberTests{
	
}

