package com.zoho.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.BaseTest;

public class SignUpPage {

    WebDriver driver = BaseTest.getInstance().getDriver();

    private By emailElement = By.name("email");
    private By passwordElement = By.name("password");
    private By viewPasswordButton = By.xpath("//button[@class='zpassword-show']");
    private By termsOfServiceCheckbox = By.id("signup-termservice");
    private By submitButton = By.id("signupbtn");

}
