package Steps;

import Pages.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pagefactory.HomePage_PF;

import java.util.concurrent.TimeUnit;

import static org.junit.Assert.assertTrue;

public class LoginDemoSteps_PF {

    WebDriver driver = null;
    LoginPage login;
    @Given("Browser is open")
    public void browserIsOpen() {
        System.out.println(" I am inside browser is opn ");
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(40, TimeUnit.SECONDS);
        driver.manage().timeouts().pageLoadTimeout(40, TimeUnit.SECONDS);
        driver.manage().window().maximize();
    }

    @And("user is on login page")
    public void userIsOnLoginPage() {
        driver.navigate().to("https://www.saucedemo.com/");

    }

    @When("user enters <userame> and <password>")
    public void userEntersUserameAndPassword(String username, String password) throws InterruptedException{
        login = new LoginPage(driver);
        login.enterUsername(username);
        login.enterPassword(password);
        Thread.sleep(2000);

    }

    @And("click on login")
    public void clickOnLogin() {
    }

    @Then("user is navigated to home page")
    public void userIsNavigatedToHomePage() throws InterruptedException{
        HomePage_PF home = new HomePage_PF(driver);
        assertTrue(login.checkLogoutIsDisplayed());
        Thread.sleep(2000);
        driver.close();
    }
}
