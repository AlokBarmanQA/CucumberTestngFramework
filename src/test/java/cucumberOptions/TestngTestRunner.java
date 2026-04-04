package cucumberOptions;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "features", glue = "stepDefinitions", monochrome = true, plugin = {
		"html:test-output/cucumber.html", "json:test-output/cucumber.json"
		}
		, tags="@regression", dryRun=false
				)
public class TestngTestRunner extends AbstractTestNGCucumberTests {
	//"com.aventstack.extentreports.cucumber.adapter.ExextentCucumberAdapter:"
	//, tags="@regression"
//	@Override
//	@DataProvider(parallel = true)
//	public Object[][] scenarios() {
//		return super.scenarios();
//	}
}
