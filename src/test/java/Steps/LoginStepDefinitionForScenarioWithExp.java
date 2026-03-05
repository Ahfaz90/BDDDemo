package Steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginStepDefinitionForScenarioWithExp {
   private WebDriver driver;

    @Given("User is on the Home page")
    public void userIsOnTheHomePage() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

    }

    @When("User navigate to Login page")
    public void userNavigateToLoginPage() {
        System.out.println("User_navigate_to_Login_page");
    }

    @And("User enters {string} and {string}")
    public void userEntersAnd(String username, String password) {
        System.out.println("User name is "+ username + "password is "+ password);
        driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys(username);
        driver.findElement(By.xpath("//input[@id='password']")).sendKeys(password);
        driver.findElement(By.xpath("//input[@id='login-button']")).click();
    }

    @Then("message displayed login successfully")
    public void messageDisplayedLoginSuccessfully() {
    }
}
