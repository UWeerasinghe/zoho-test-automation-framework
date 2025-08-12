package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BaseTest {

    private static BaseTest testAppObj;
    private WebDriver driver;
    PropertyFileReader reader = new PropertyFileReader();

    public  static BaseTest getInstance(){
        if(testAppObj == null){
            testAppObj = new BaseTest();
            return testAppObj;
        }
        else return testAppObj;
    }

    public WebDriver getDriver(){
        return driver;
    }

    private void setDriver(WebDriver driver){
        this.driver = driver;
    }

    public void openBrowser(){
        String browser = reader.getData("config","browser");

        if(browser.isEmpty()){
            throw new IllegalArgumentException("Browser value is not specified in config.properties");
        }
        if(browser.equalsIgnoreCase("Chrome")){
            driver = new ChromeDriver();
        }
        else if(browser.equalsIgnoreCase("Firefox")){
            driver = new FirefoxDriver();
        }
        else if(browser.equalsIgnoreCase("Edge")){
            driver = new EdgeDriver();
        }
        else{
            throw new IllegalArgumentException("Unsupported browser: " + browser);
        }

        driver.manage().window().maximize();
    }

    public void navigateToUrl(){
        String baseUrl = reader.getData("config","url");
        driver.get(baseUrl);
    }

    public void closeBrowser(){
        driver.close();
    }
}
