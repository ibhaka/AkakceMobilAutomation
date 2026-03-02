package com.akakce.runner;

import com.akakce.base.BaseTest;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.akakce.stepdefinitions",
        plugin = {"pretty", "html:target/cucumber-reports.html"}
)
public class TestRunner extends AbstractTestNGCucumberTests {

    @BeforeClass
    public void setUp() throws Exception {
        BaseTest.initDriver();
    }

    @AfterClass
    public void tearDown() {
        BaseTest.quitDriver();
    }
}