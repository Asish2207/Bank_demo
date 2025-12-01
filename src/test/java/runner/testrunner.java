package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features="src/test/resources/Features",
		glue= "Stepdefinitions",
		monochrome=true)

public class testrunner extends AbstractTestNGCucumberTests {

}
