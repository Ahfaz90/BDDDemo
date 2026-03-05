package Steps;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class MyStepdefs {
    @Given("User should be logged in and should be present on his wall")
    public void userShouldBeLoggedInAndShouldBePresentOnHisWall() throws Throwable {
        System.out.println("Logged in");
        throw new PendingException();


    }

    @When("I type the message in the box")
    public void iTypeTheMessageInTheBox() throws Throwable{
        System.out.println("Message");
        throw new PendingException();


    }

    @And("Click on post button")
    public void clickOnPostButton() throws Throwable {
        System.out.println("Post");
        throw new PendingException();


    }

    @Then("the msg should get posted.")
    public void theMsgShouldGetPosted() throws Throwable {
        System.out.println("Posted");
        throw new PendingException();
    }


}
