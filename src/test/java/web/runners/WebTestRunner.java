package web.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features/web",
        glue = "web.stepdefinitions",
        tags = "@web",
        plugin = {
                "pretty",
                "html:build/reports/cucumber/web-report.html",
                "json:build/reports/cucumber/web-report.json"
        }
)
public class WebTestRunner {
}