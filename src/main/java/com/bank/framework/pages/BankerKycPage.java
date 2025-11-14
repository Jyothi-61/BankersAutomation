package com.bank.framework.pages;

import com.bank.framework.utils.WebWaitHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class BankerKycPage {
    WebDriver webDriver;
    private WebWaitHelper wait;

    private final By NO_KYC_PENDING = By.xpath("//h3");
    public BankerKycPage(WebDriver driver) {
        this.webDriver=driver;
        this.wait=new WebWaitHelper(this.webDriver);
    }

    public void approve(String name, String email) throws InterruptedException {
        Thread.sleep(5000);
        WebElement element=wait.findElement(By.xpath("//button[contains(text(),\"Approve\")]"));
        element.click();
    }

    public void reject(String name, String email) throws InterruptedException {
        Thread.sleep(5000);
        WebElement element=wait.findElement(By.xpath("////button[contains(text(),\"Reject\")]"));
        element.click();
    }

    public boolean checkCustomerProfilePresent(String name, String email) {
        List<WebElement> element=webDriver.findElements(By.xpath("//li[contains(text(),'"+name+"')]/following-sibling::li[contains(text(),'"+email+"')]"));
         System.out.println(element.isEmpty());
        return element.isEmpty();
    }

    public int pendingKyc() {
        List<WebElement> element=webDriver.findElements(NO_KYC_PENDING);
        return element.size();
    }
}
