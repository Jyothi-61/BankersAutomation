package com.bank.framework.pages;

import com.bank.framework.utils.WebWaitHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PortalPage {
    WebDriver webDriver;
    private WebWaitHelper wait;
    WebElement element;
    public PortalPage(WebDriver driver) {
        this.webDriver=driver;
        this.wait=new WebWaitHelper(this.webDriver);
    }

    public void clickButton(String button) throws InterruptedException {
        Thread.sleep(3000);
        if(button.equalsIgnoreCase("Search Account")){
            wait.findElement(By.xpath("//button[text()='Search Account']")).click();
        }
        else if (button.equalsIgnoreCase("Kyc Updates")) {
            wait.findElement(By.xpath("//button[text()='Kyc Updates']")).click();
        }
        else{
            wait.findElement(By.xpath("//button[text()='Dashboard']")).click();

        }

    }


}
