package com.example.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * TestRunner class configures and executes Cucumber scenarios using TestNG.
 * This runner is configured to generate JSON reports and support tag-based execution.
 * Supports parallel execution for improved test performance.
 */
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.example.stepdefinitions", "com.example.hooks"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/cucumber-html-report",
                "json:target/cucumber-reports/Cucumber.json",
                "junit:target/cucumber-reports/Cucumber.xml",
                "timeline:target/cucumber-reports/timeline"
        },
        monochrome = true,
        publish = false,
        tags = "@Regression or @Smoke"
)
public final class TestRunner extends AbstractTestNGCucumberTests {

    /**
     * Configures parallel execution of scenarios.
     * Each scenario runs in a separate thread for better performance.
     *
     * @return Object array for TestNG data provider
     */
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}