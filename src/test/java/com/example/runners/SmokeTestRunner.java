package com.example.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * SmokeTestRunner class configures and executes smoke test scenarios using TestNG.
 * This runner is specifically configured for smoke testing with @Smoke tag.
 * Supports parallel execution for improved test performance.
 */
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.example.stepdefinitions", "com.example.hooks"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/smoke-html-report",
                "json:target/cucumber-reports/Smoke.json",
                "junit:target/cucumber-reports/Smoke.xml"
        },
        monochrome = true,
        publish = false,
        tags = "@Smoke"
)
public final class SmokeTestRunner extends AbstractTestNGCucumberTests {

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