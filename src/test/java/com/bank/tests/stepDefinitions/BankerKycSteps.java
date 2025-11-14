package com.bank.tests.stepDefinitions;

import com.bank.framework.core.DriverFactory;
import com.bank.framework.pages.BankerKycPage;
import io.cucumber.java.Scenario;
import io.cucumber.java.bs.A;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class BankerKycSteps {

    Scenario scenario;
    BankerKycPage bankerKycPage;
    boolean kycPresent;

    @io.cucumber.java.Before
    public void beforeScenario(Scenario scenario){
        this.scenario=scenario;
    }


    @Then("displays customer kyc pendings")
    public void displaysCustomerKycPendings() {
            bankerKycPage=new BankerKycPage(DriverFactory.getDriver());
            int i=bankerKycPage.pendingKyc();
            if(i==1){
                System.out.println(i);
                kycPresent=true;
            }
            else if (i==0) {
                System.out.println(i);
                kycPresent=false;
            }
        if(!kycPresent && scenario.getSourceTagNames().contains("@IfNoKyc")){
            System.out.println("in" +kycPresent);
            Assert.fail();
        }
        Assert.assertTrue(true);

    }
    @When("banker {string} the customer profile name {string} email {string}")
    public void bankerApproveTheCustomerProfileNameEmail(String status,String name, String email) throws InterruptedException {

        if(status.equalsIgnoreCase("approve")) {
            bankerKycPage.approve(name, email);
        }
        else if (status.equalsIgnoreCase("reject")) {
            bankerKycPage.reject(name,email);
        }
    }



    @Then("check approved declined customer profile is present or not name {string} email {string}")
    public void checkApprovedDeclinedCustomerProfileIsPresentOrNotNameEmail(String name, String email) throws InterruptedException {
        Thread.sleep(2000);
        boolean res=bankerKycPage.checkCustomerProfilePresent(name,email);
        Assert.assertEquals(res,true);
    }
}
