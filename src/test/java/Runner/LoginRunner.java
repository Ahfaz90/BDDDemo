package Runner;


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(features = {"src/test/resources/feature/loginwithmultipledata.feature"},glue = {"Steps"},
       // plugin = {"pretty","html:target/HtmlReports"})
//plugin = {"pretty","json:target/report.json"})
plugin = {"pretty","junit:taget/report.xml"})

public class LoginRunner {
}
