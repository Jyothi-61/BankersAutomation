package com.bank.tests.stepDefinitions;

import com.bank.framework.core.DriverFactory;
import com.bank.framework.pages.PortalPage;
import com.bank.framework.pages.SearchAccountPage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class SearchAccountSteps {

    PortalPage portalPage;
    SearchAccountPage searchAccountPage;
//    @Given("the banker is logged in")
//    public void theBankerIsLoggedIn() {
//        // Write code here that turns the phrase above into concrete actions
//        bankerLoginPage=new BankerLoginPage(DriverFactory.getDriver());
//        bankerLoginPage.enterUsername();
//        bankerLoginPage.enterPassword();
//        bankerLoginPage.clickLogin();
//
//    }
    @When("the banker clicks on {string} button")
    public void theBankerClicksOnButton(String button) throws InterruptedException {
        // Write code here that turns the phrase above into concrete actions
        portalPage=new PortalPage(DriverFactory.getDriver());
        portalPage.clickButton(button);
    }

    @Then("enters the valid account number {string}")
    public void entersTheValidAccountNumber(String accountNumber) {
        // Write code here that turns the phrase above into concrete actions
        searchAccountPage=new SearchAccountPage(DriverFactory.getDriver());
        searchAccountPage.enterAccountNumber(accountNumber);
    }

    @Then("clicks submit")
    public void clicksSubmit() {
        // Write code here that turns the phrase above into concrete actions
        searchAccountPage.clickSubmit();
    }

    @Then("account details will be displayed")
    public void accountDetailsWillBeDisplayed() {
        // Write code here that turns the phrase above into concrete actions
        boolean isDisplayed=searchAccountPage.accountIsDisplayed();
        Assert.assertTrue(isDisplayed);
    }


    @Then("enters the invalid account number {string}")
    public void entersTheInvalidAccountNumber(String accountNumber) {
        searchAccountPage=new SearchAccountPage(DriverFactory.getDriver());
        searchAccountPage.enterAccountNumber(accountNumber);

    }

    @Then("shows invalid account number try again")
    public void showsInvalidAccountNumberTryAgain() {
        String result=searchAccountPage.getDisplayedMessage();
        Assert.assertEquals(result, "❌ Invalid account number. Please try again.");
    }
}
