package com.bank.tests.stepDefinitions;
import com.bank.framework.core.DriverFactory;
import com.bank.framework.pages.BankerLoginPage;
import com.bank.framework.pages.BankerRegisterPage;
import com.bank.framework.utils.ConfigReader;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class BankerRegisterSteps {
    BankerLoginPage bankerLoginPage;
    BankerRegisterPage bankerRegisterPage;
    @Given("banker should open login page")
    public void bankerIsOnBankerLoginPage() {
        // Write code here that turns the phrase above into concrete actions
         bankerLoginPage=new BankerLoginPage(DriverFactory.getDriver());
        bankerLoginPage.openLoginPage(ConfigReader.get("bankerUrl"));
    }

    @Then("click on New user Register button")
    public void clickOnNewUserRegisterButton() {
        // Write code here that turns the phrase above into concrete actions
        bankerLoginPage.clickNewRegister();
    }

    @When("banker fills the details username {string} password {string} and branch {string} and click submit")
    public void bankerFillsTheDetailsUsernamePasswordAndBranchAndClickSubmit(String username, String password, String branch) {
        // Write code here that turns the phrase above into concrete actions
        bankerRegisterPage=new BankerRegisterPage(DriverFactory.getDriver());
        bankerRegisterPage.enterUserName(username,password,branch);
        bankerRegisterPage.submit();
    }


    @Then("there will be an alertbox contains {string}")
    public void thereWillBeAnAlertboxContains(String expected) {
        String result=bankerRegisterPage.alertBox();
        Assert.assertEquals(expected, result);
    }
}
