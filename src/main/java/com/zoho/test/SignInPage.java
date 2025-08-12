package com.zoho.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.BaseTest;
import utils.WaitCollection;

public class SignInPage {

    WebDriver driver = BaseTest.getInstance().getDriver();
    WaitCollection wait = new WaitCollection();

    private By emailElement = By.id("login_id");
    private By nextButton = By.id("nextbtn");
    private By passwordElement = By.id("password");
    private By submitButton = By.id("nextbtn");
    private By blankErrorMessageElement = By.xpath("//*[@id='getusername']/span/div[4]");
    private By invalidErrorMessageElement = By.xpath("//*[@id='password_container']/div[2]/div[1]");


    public HomePage login(String email, String password){

        wait.waitUntilElementEnabled(emailElement, 10);
        driver.findElement(emailElement).sendKeys(email);
        driver.findElement(nextButton).click();
        if(!email.isEmpty()) {
            wait.waitUntilElementEnabled(passwordElement, 10);
            driver.findElement(passwordElement).sendKeys(password);
            driver.findElement(submitButton).click();
        }
        return new HomePage();
    }

    public String getInvalidErrorMessage(){
        wait.waitUntilElementVisible(invalidErrorMessageElement, 10);
        return driver.findElement(invalidErrorMessageElement).getText();
    }

    public String getBlankErrorMessage(){
        return driver.findElement(blankErrorMessageElement).getText();
    }
}
