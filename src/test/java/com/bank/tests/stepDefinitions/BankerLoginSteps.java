package com.bank.tests.stepDefinitions;

import com.bank.framework.core.DriverFactory;
import com.bank.framework.pages.BankerLoginPage;
import com.bank.framework.utils.ConfigReader;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;
import org.openqa.selenium.Alert;

public class BankerLoginSteps {
    BankerLoginPage bankerLoginPage;
    @Given("banker is on banker login page")
    public void bankerIsOnBankerLoginPage() {
        // Write code here that turns the phrase above into concrete actions
        bankerLoginPage=new BankerLoginPage(DriverFactory.getDriver());
        bankerLoginPage.openLoginPage(ConfigReader.get("bankerUrl"));
    }

    @When("banker enters username {string} and password {string} and click login")
    public void bankerEntersUsernameAndPassword(String username, String password) {
        // Write code here that turns the phrase above into concrete actions
        bankerLoginPage.enterUsername(username);
        bankerLoginPage.enterPassword(password);
        bankerLoginPage.clickLogin();

    }

    @Then("banker redirect to banker portal")
    public void bankerRedirectToBankerportal() {
        // Write code here that turns the phrase above into concrete actions
        boolean result=bankerLoginPage.isBankerPortalFound();
        Assert.assertTrue(result);
    }

    @Then("alert box should display User not found")
    public void alertBoxShouldDisplayUserNotFound() {
        String result=bankerLoginPage.displayedAlert();
        Assert.assertEquals("User not Found",result);
    }

    @Then("alert box should display Password doesnot match")
    public void alertBoxShouldDisplayPasswordDoesnotMatch() {
        String result=bankerLoginPage.displayedAlert();
        Assert.assertEquals("Password doesnot match",result);
    }
}
