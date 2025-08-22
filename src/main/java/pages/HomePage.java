package pages;

import config.PropertyReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.SeleniumUtils;

public class HomePage  {

    private WebDriver driver;
    private SeleniumUtils utils;
    private PropertyReader config;

    @FindBy(xpath = "//div[text()=\"Swag Labs\"]")
    private WebElement swagLabshomepagetitle;

    @FindBy(xpath = "//span[text()=\"Products\"]")
    private WebElement productTitle;

    @FindBy(xpath = "")
    private WebElement txh;



    public HomePage(WebDriver driver) {
        if (driver == null) {
            throw new IllegalArgumentException("WebDriver must not be null");
        }
        this.driver = driver;
        this.utils = new SeleniumUtils(driver, 10);
        PageFactory.initElements(driver, this);

        this.config = new PropertyReader();
        this.config.loadProperties("src/test/resources/TestData/LoginData.properties");
    }

    public Boolean homePageTitleValidation() {
        Boolean value=swagLabshomepagetitle.isDisplayed();
        return value;
    }
    public Boolean productTitleValidation() {
        Boolean value=productTitle.isDisplayed();
        return value;
    }
    public void addToCart() {

    }

}