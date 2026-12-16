package api.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features/api",
        glue = "api.stepdefinitions",
        tags = "@api",
        plugin = {"pretty", "html:build/reports/cucumber/api-report.html", "json:build/reports/cucumber/api-report.json"}
)
public class ApiTestRunner {
}