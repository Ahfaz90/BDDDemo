package Runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(features = {"src/test/resources/feature/LoginDemo.feature"},glue = {"Steps.LoginDemoSteps_PF"},
        // plugin = {"pretty","html:target/HtmlReports"})
//plugin = {"pretty","json:target/report.json"})
        plugin = {"pretty","junit:taget/report.xml"})

public class LoginDemoRunner {
}
