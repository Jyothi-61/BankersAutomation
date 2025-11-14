package com.bank.framework.core;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class DriverFactory {

    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static void init(){
        if(driver.get() == null){
            WebDriver webDriver = new EdgeDriver();
            webDriver.manage().window().maximize();
            driver.set(webDriver);
        }
    }

    public static WebDriver getDriver(){
        return driver.get();
    }

    public static void quit(){
        if(driver.get()!=null){
            driver.get().quit();
            driver.remove();
        }
    }

}
