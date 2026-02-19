package com.example.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * UITestRunner class configures and executes UI test scenarios using TestNG.
 * This runner is specifically configured for UI testing with @UI tag.
 * Supports parallel execution for improved test performance.
 */
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.example.stepdefinitions", "com.example.hooks"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/ui-html-report",
                "json:target/cucumber-reports/UI.json",
                "junit:target/cucumber-reports/UI.xml"
        },
        monochrome = true,
        publish = false,
        tags = "@UI"
)
public final class UITestRunner extends AbstractTestNGCucumberTests {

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