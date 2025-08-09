package com.nopcommerce.acceptancetest.testRunner;

import org.junit.runner.RunWith;
import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;


@RunWith(Cucumber.class)
@CucumberOptions(
		features=".//src/test/resources/Features",
		glue="com.nopcommerce.acceptancetest.stepDefinitions",
		dryRun=false,
		monochrome=false,
		plugin= {"pretty",
					"json:target/MyReports/report.json",
					"junit:target/MyReports/report.xml"
					},
		tags = {"@mytest"}
		)
public class RunCucumberMyTest {


	
}
