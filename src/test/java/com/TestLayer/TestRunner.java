package com.TestLayer;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = {"C:\\Users\\skhemkar\\git\\Hooks_Cucumber\\src\\test\\resources\\AllFeature1\\test1.feature"},//feature file location
		extraGlue = {"com.StepDefinationLayer3"}, //package name
		dryRun = false,
//				tags = "@Sanity1 or not @Regression",	
		plugin = {
				"html: Reports1/test.html",
				"json: Reports1/test.json",
				"junit: Reports1/test.xml",
				"pretty: Reports1/test.txt"
		}
		
		
		)

public class TestRunner extends AbstractTestNGCucumberTests{
	

}
