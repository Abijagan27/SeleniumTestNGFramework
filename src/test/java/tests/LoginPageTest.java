package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginPageTest extends BaseTest {
    LoginPage lp;
    @BeforeMethod
    public void setupPage() {
        lp = new LoginPage(driver);
    }

    @Test
    public void logintotheApp()
    {
        String text=lp.loginPageTitleValidation();
        Assert.assertEquals(text,"Swag Labs");
        lp.loginIntoApp();
    }

}
