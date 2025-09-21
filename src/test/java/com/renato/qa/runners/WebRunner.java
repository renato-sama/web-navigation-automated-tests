package com.renato.qa.runners;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.renato.qa.modules.AutomatedLogin",
        plugin = {"pretty", "html:target/cucumber-reports.html"},
        monochrome = true
)
public class WebRunner {
}