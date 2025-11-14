package com.bank.framework.pages;

import com.bank.framework.utils.WebWaitHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BankerDashboardPage {
    WebDriver webDriver;
    private WebWaitHelper wait;
    public BankerDashboardPage(WebDriver driver) {
        this.webDriver=driver;
        this.wait=new WebWaitHelper(this.webDriver);
    }

    public boolean isBarGraphDisplayed() {

        WebElement bargraph= wait.findElement(By.xpath("//h4[text()='Number of Accounts']/following-sibling::div/div/canvas"));
        return bargraph.isDisplayed();
    }

    public boolean isPieChartDisplayed() {
        WebElement piechart= wait.findElement(By.xpath("//h4[text()='Customer Profiles by Age Group']/following-sibling::div/div/canvas"));
        return piechart.isDisplayed();
    }
    public boolean isAccountsPresent() {

        WebElement bargraph= wait.findElement(By.xpath("//h4[text()='Number of Accounts']/following-sibling::div/div/p[contains(normalize-space(text()),'No Accounts')]"));
        return bargraph.isDisplayed();
    }

    public boolean isCustomersPresent() {
        WebElement piechart= wait.findElement(By.xpath("//h4[text()='Customer Profiles by Age Group']/following-sibling::div/div/p[contains(normalize-space(text()),'No Customers')]"));
        return piechart.isDisplayed();
    }
}
