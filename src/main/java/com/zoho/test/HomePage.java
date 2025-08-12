package com.zoho.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.BaseTest;
import utils.WaitCollection;

public class HomePage {

    WebDriver driver = BaseTest.getInstance().getDriver();
    //public String currentUrl = driver.getCurrentUrl();
    WaitCollection wait = new WaitCollection();

    private By cRMLogo = By.xpath("//*[@class='_logo-crm _logo-x96 zod-app-logo']");
    private By logoLable = By.className("app-nm");
    ////private By profileIcon = By.id("ztb-user-id");
    private By profileIcon = By.id("ztb-profile-image-pre");

    public String getPageUrl(){
        wait.waitUntilElementEnabled(profileIcon, 10);
        return driver.getCurrentUrl();
    }

//    public void clickOnCRMLogo(){
//        driver.findElement(cRMLogo).click();
//    }
//
//    public void clickOnCRMLable(){
//        driver.findElements(logoLable);
//    }
}
