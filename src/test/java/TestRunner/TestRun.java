package TestRunner;


import org.junit.runner.RunWith;

import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.Cucumber;






@RunWith(Cucumber.class)
@CucumberOptions
(
		features="src/test/resources/FeatureBackground/Backg.feature",
		glue="StepDefinitions",
		dryRun=false,
		monochrome=true,
		plugin= {"pretty","html:target/cucumber-reports.html"}
		
		)
public class TestRun {

}
