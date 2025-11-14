package com.bank.tests.stepDefinitions;

import com.bank.framework.core.DriverFactory;
import com.bank.framework.pages.BankerDashboardPage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.asserts.SoftAssert;

import java.sql.Driver;

public class DashboardSteps {

    BankerDashboardPage bankerDashboardPage;

    @Then("the graphs should display if data is present")
    public void theGraphsShouldDisplay() {
        // Write code here that turns the phrase above into concrete actions
        bankerDashboardPage=new BankerDashboardPage(DriverFactory.getDriver());


        boolean bargraph=bankerDashboardPage.isBarGraphDisplayed();
        boolean piechart=bankerDashboardPage.isPieChartDisplayed();

        SoftAssert softAssert=new SoftAssert();
        softAssert.assertTrue(bargraph);
        softAssert.assertTrue(!piechart);


    }

    @Then("displays no Accounts and No Customers")
    public void displaysNoAccountsAndNoCustomers() {
        bankerDashboardPage=new BankerDashboardPage(DriverFactory.getDriver());
        boolean accounts=bankerDashboardPage.isAccountsPresent();
        boolean customers=bankerDashboardPage.isCustomersPresent();

        SoftAssert softAssert=new SoftAssert();
        softAssert.assertTrue(accounts);
        softAssert.assertTrue(customers);
        // Write code here that turns the phrase above into concrete actions
    }
}

