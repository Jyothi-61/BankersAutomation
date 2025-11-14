package com.bank.framework.pages;

import com.bank.framework.utils.WebWaitHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SearchAccountPage {

    WebDriver webDriver;
    WebWaitHelper wait;
    String accountNumber;
    private final By ACCOUNTNUMBER=By.id("accountNumber");
    private final By SUBMIT_BUTTON=By.xpath("//button[text()='Search']");
    private final By ACCOUNTDISPLAYED=By.xpath("//p[@id='accountNumber']");
    private final By DISPLAYED=By.xpath("//p[@id='invalidAccount']");
    public SearchAccountPage(WebDriver driver) {
        this.webDriver=driver;
        this.wait=new WebWaitHelper(webDriver);
    }
    public void enterAccountNumber(String accountNumber) {
        this.accountNumber=accountNumber;
        WebElement element= wait.findElement(ACCOUNTNUMBER);
        element.sendKeys(accountNumber);
    }

    public void clickSubmit() {
        WebElement element= wait.findElement(SUBMIT_BUTTON);
        element.click();
    }


    public boolean accountIsDisplayed() {

        WebElement element= wait.findElement(ACCOUNTDISPLAYED);
        if(element.getText().equals("Account Number: "+accountNumber)){
            return true;
        }
        else{
            return false;
        }


    }

    public String getDisplayedMessage() {
        WebElement element= wait.findElement(DISPLAYED);
        return element.getText();
    }
}
