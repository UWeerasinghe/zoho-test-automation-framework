package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitCollection {

    WebDriver driver = BaseTest.getInstance().getDriver();

    public WebElement waitUntilElementEnabled(By locator, int timeout) {
        WebElement element = new WebDriverWait(driver, Duration.ofSeconds(timeout)).until
                (ExpectedConditions.elementToBeClickable(locator));
        return element;
    }

    public WebElement waitUntilElementVisible(By locator, int timeout){
        WebElement element = new WebDriverWait(driver, Duration.ofSeconds(timeout)).until(ExpectedConditions.visibilityOfElementLocated(locator));
        return element;
    }
}
