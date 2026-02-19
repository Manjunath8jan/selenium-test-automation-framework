package com.example.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * ApiTestRunner class configures and executes API test scenarios using TestNG.
 * This runner is specifically configured for API testing with @API tag.
 * Supports parallel execution for improved test performance.
 */
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.example.stepdefinitions", "com.example.hooks"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/api-html-report",
                "json:target/cucumber-reports/API.json",
                "junit:target/cucumber-reports/API.xml"
        },
        monochrome = true,
        publish = false,
        tags = "@API"
)
public final class ApiTestRunner extends AbstractTestNGCucumberTests {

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