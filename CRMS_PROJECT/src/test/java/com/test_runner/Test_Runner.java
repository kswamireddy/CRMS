package com.test_runner;

import io.cucumber.junit.CucumberOptions;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;

@RunWith(Cucumber.class)

@CucumberOptions(features = "C:/Users/Swami Reddy/eclipse-workspace/CRMS_PROJECT/CRMS_PROJECT/src/test/resource/com/features/crms_master_data.feature", glue = {
		"com.step_definition", "com.hooks" }, plugin = { "pretty", "html:output-type",
				"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:" })
public class Test_Runner {

}
