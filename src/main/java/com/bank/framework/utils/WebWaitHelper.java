package com.bank.framework.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

import java.time.Duration;
import java.util.List;
import java.util.function.Function;

public class WebWaitHelper {
    private WebDriver driver;
    private FluentWait<WebDriver> wait;

    public WebWaitHelper(WebDriver driver){
        this.driver = driver;
        this.wait = new FluentWait<>(this.driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofMillis(500))
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class)
                .ignoring(Exception.class)
                .ignoring(ElementNotInteractableException.class);
    }


    public WebElement waitForVisibility(By locator){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }


    public WebElement waitForClickable(By locator){
        return this.wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public WebElement waitForPresence(By locator){
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }


    public boolean waitForText(By locator,String text){
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(locator,text));
    }

    public boolean waitForUrlContains(String url_part){
        return wait.until(ExpectedConditions.urlContains(url_part));
    }

    public <K> K until(Function<WebDriver,K> condition){
        return wait.until(condition);
    }

    public WebElement findElement(By locator){
        return this.waitForVisibility(locator);
    }

    public List<WebElement> findElements(By locator){
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    public void clearAndSet(By locator,String value){
        WebElement wl = this.waitForVisibility(locator);
        wl.clear();
        wl.sendKeys(value);
    }

    public void click(By locator){
        this.waitForClickable(locator).click();
    }

    public String getText(By locator){
        try{
            return this.waitForVisibility(locator).getText();
        }
        catch(Exception e){
            return e.getMessage();
        }
    }

    public Alert waitForAlert(){
        return wait.until(ExpectedConditions.alertIsPresent());
    }

}
