package com.TestLayer;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = {"D:\\Wishtree\\UpSkill\\Eclipse_Projects\\CUCUMBER\\HooksInCucumber\\src\\test\\resources\\AllFeature\\test.feature"},
		extraGlue = {"com.StepDefinationLayer2"}, //package name
		dryRun = false,
				tags = "@Sanity or not @Regression",	//for facebook page tag is @Regression
		plugin = {
				"html: Reports/test1.html",
				"json: Reports/test1.json",
				"junit: Reports/test1.xml",
				"pretty: Reports/test1.txt"
		}
		
		
		)

public class TestRunner extends AbstractTestNGCucumberTests{
	

}
