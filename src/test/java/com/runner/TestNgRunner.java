package com.runner;

import org.junit.runner.RunWith;
import org.testng.annotations.DataProvider;

import io.cucumber.junit.Cucumber;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;

@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/resources/features",glue="com.stepdef",dryRun=false,
monochrome=true)



    public class TestNgRunner extends AbstractTestNGCucumberTests {
//
//  	@Override
//  	@DataProvider(parallel = true)
//  	public Object[][] scenarios() {
//  		return super.scenarios();
//  	}
//   
}

