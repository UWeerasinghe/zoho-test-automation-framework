package tests;

import com.zoho.test.HomePage;
import com.zoho.test.LandingPage;
import com.zoho.test.SignInPage;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utils.BaseTest;
import utils.ExcelFileReader;

import java.io.IOException;

public class LoginTest {

    LandingPage ladingPage;
    SignInPage signInPage;
    HomePage homePage;
    ExcelFileReader reader = new ExcelFileReader();

    @BeforeMethod
    public void setUp() {
        BaseTest.getInstance().openBrowser();
        BaseTest.getInstance().navigateToUrl();
        ladingPage = new LandingPage();
        signInPage = ladingPage.clickOnSignInLink();
    }

    @DataProvider(name="loginData")
    public Object[][] loginData() throws IOException {
        return reader.getData("testdata","login");
    }

//    @Test(dataProvider = "loginData")
//    public void testLogin() {
//        homePage = signInPage.login("weerasingheudari@gmail.com","13Gupw@93");
//
//        Assert.assertEquals(homePage.getPageUrl(), "https://home.zoho.com/home", "Failed to navigate to Home Page");
//        ExcelFileReader data = new ExcelFileReader();
//        try {
//            data.getData("testdata", "login");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }

    @Test(dataProvider = "loginData")
    public void testLogin(String username, String password, String expectedResult) {
        homePage = signInPage.login(username,password);

        switch (expectedResult){
            case "valid":
                Assert.assertEquals(homePage.getPageUrl(), "https://home.zoho.com/home", "Failed to navigate to Home Page");
                break;

            case "invalid":
                Assert.assertEquals(signInPage.getInvalidErrorMessage(), "Incorrect password. Please try again.", "Unexpected output for invalid credentials scenario");
                break;

            case "blank":
                Assert.assertEquals(signInPage.getBlankErrorMessage(), "Please enter your email address or mobile number", "Unexpected output for blank credentials scenario");
                break;
        }
    }

    @AfterMethod
    public void tearDown() {

    }
}
