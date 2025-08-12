package com.zoho.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.BaseTest;

public class LandingPage {

    WebDriver driver = BaseTest.getInstance().getDriver();

    private By signUpButton = By.linkText("Sign Up");
    private By signInButton = By.linkText("Sign In");

    public SignUpPage clickOnSignUpLink(){

        driver.findElement(signUpButton).click();
        return new SignUpPage();
    }

    public SignInPage clickOnSignInLink(){

        driver.findElement(signInButton).click();
        return new SignInPage();
    }

}
