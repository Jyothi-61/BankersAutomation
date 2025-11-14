package com.bank.framework.pages;

import com.bank.framework.utils.WebWaitHelper;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BankerLoginPage {
    private final WebDriver driver;
    private WebWaitHelper wait;
    private final By USERNAME = By.id("username");
    private final By PASSWORD = By.id("password");
    private final By LOGIN_BUTTON = By.id("button");
    private final By BANKER_PORTAL=By.className("navbar-brand");
    private final By NEW_REGISTER_BUTTON=By.xpath("//a[@href='#/register']");

    public BankerLoginPage(WebDriver driver){
        this.driver = driver;
        this.wait=new WebWaitHelper(this.driver);
    }

    public void openLoginPage(String url){
        driver.get(url);
    }

    public void enterUsername(String username){

        driver.findElement(USERNAME).sendKeys(username);
        System.out.println("UserName is clicked!");
    }

    public void enterPassword(String password){
        driver.findElement(PASSWORD).sendKeys(password);
    }


    public void clickLogin(){
        driver.findElement(LOGIN_BUTTON).click();

    }

    public boolean isBankerPortalFound(){
        try{
            WebElement portal = wait.waitForVisibility(BANKER_PORTAL);
            return portal.isDisplayed();

        }
        catch(Exception e) {
            System.out.println("Found Some Error : "+e.getMessage());
            return false;
        }
    }

    public void clickNewRegister(){
        WebElement register= driver.findElement(NEW_REGISTER_BUTTON);
        register.click();
    }


    public String displayedAlert() {
        Alert alert=wait.waitForAlert();

        return alert.getText();
    }
}
