package com.bank.framework.pages;

import com.bank.framework.utils.WebWaitHelper;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class BankerRegisterPage {
    private final WebDriver driver;
    private WebWaitHelper wait;
    private final By USERNAME = By.id("username");
    private final By PASSWORD = By.id("password");
    private final By BRANCH= By.id("branch");
    private final By SUBMIT_BUTTON = By.xpath("//button[@type='submit']");

    public BankerRegisterPage(WebDriver driver){
        this.driver = driver;
        this.wait=new WebWaitHelper(this.driver);
    }


    public void enterUserName(String username, String password, String branch) {
        driver.findElement(USERNAME).sendKeys(username);
        driver.findElement(PASSWORD).sendKeys(password);

            WebElement element=wait.waitForPresence(By.xpath("//option[contains(text(),'"+branch+"')]"));
            if(element.isEnabled()){
                WebElement select=driver.findElement(BRANCH);
                Select dropdown=new Select(select);
                dropdown.selectByVisibleText(branch);
            }

    }

    public void submit() {
        driver.findElement(SUBMIT_BUTTON).click();
    }


    public String alertBox() {
        Alert alert= wait.waitForAlert();
        return alert.getText();
    }
}
