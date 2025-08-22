package StepDefinitions;

import base.BaseTest;
import com.aventstack.extentreports.Status;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.HomePage;
import pages.LoginPage;
import utils.SeleniumUtils;

import java.util.logging.Logger;

public class LoginPageTest extends BaseTest {

    LoginPage lp;
    HomePage hp;

    @Before
    public void setUp() throws InterruptedException {
        launchBrowser(); // ✅ Launch browser from BaseTest
        lp = new LoginPage(driver);// ✅ Initialize after driver is ready
        hp=new HomePage(driver);

    }

    @Given("User logged into the application")
    public void user_logged_into_the_application() {
        test.info("Test Started:"+ "user logging using valid username and password");
        lp.loginIntoApp(); // ✅ Assuming this handles login
        test.log(Status.PASS,"Login Successful");
        //assertion
        test.log(Status.FAIL,"login failed");
        String filename=SeleniumUtils.takeScreenshot("src/test/resources/Screenshots");
        test.addScreenCaptureFromPath(filename);
    }


    @Then("Verify the homepage title")
    public void verify_the_homepage_title() {
        Boolean actualvalue=hp.homePageTitleValidation();
        Assert.assertTrue(actualvalue);
        test.log(Status.PASS,"Page Title validated");

    }

    @Then("Verify the product title")
    public void verifyTheProductTitle() {
        Boolean actualvalue=hp.productTitleValidation();
        Assert.assertTrue(actualvalue);
        test.log(Status.PASS,"product Title validated");


    }


    @Given("User Enter the username {string} and password {string}")
    public void userEnterTheUsernameAndPassword(String username, String password) {
        lp.getUsernameField().sendKeys(username);
        test.log(Status.PASS,"Entered username"+username);
       test.info(SeleniumUtils.takeScreenshot("src/test/resources/Screenshots"));
        lp.getPasswordField().sendKeys(password);
        test.log(Status.PASS,"Entered password"+password);

        lp.getLoginButton().click();
    }
    @After
    public void quit()
    {
        closeBrowser();
    }
}