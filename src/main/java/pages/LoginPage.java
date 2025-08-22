package pages;

import config.PropertyReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.SeleniumUtils;

public class LoginPage   {

    private WebDriver driver;
    private SeleniumUtils utils;
    private PropertyReader config;
    private static final Logger log = LogManager.getLogger(LoginPage.class);
    @FindBy(xpath = "//*[@id=\"user-name\"]")
    private WebElement usernameField;

    @FindBy(xpath = "//*[@id=\"password\"]")
    private WebElement passwordField;

    @FindBy(xpath = "//*[@id=\"login-button\"]")
    private WebElement loginButton;

    @FindBy(xpath = "//*[@id=\"root\"]/div/div[1]")
    public WebElement loginpageTitle;

    public LoginPage(WebDriver driver) {
        if (driver == null) {
            throw new IllegalArgumentException("WebDriver must not be null");
        }
        this.driver = driver;
        this.utils = new SeleniumUtils(driver, 10);
        PageFactory.initElements(driver, this);

        this.config = new PropertyReader();
        this.config.loadProperties("src/test/resources/TestData/LoginData.properties");
    }

    public void loginIntoApp() {
        utils.type(usernameField, config.get("username"));
        log.info("username entered "+config.get("username"));
        utils.type(passwordField, config.get("password"));
        log.info("username entered "+config.get("password"));
        utils.click(loginButton);
        log.info("login button clicked");
    }
    public WebElement getUsernameField()
    {
        return usernameField;
    }
    public WebElement getPasswordField()
    {
        return passwordField;
    }
    public WebElement getLoginButton(){

        return loginButton;
    }

    public String loginPageTitleValidation() {
        String text = utils.getText(loginpageTitle);
        System.out.println("Login Page Title: " + text);
        log.info("title retreived");
        return text;
    }
}