package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import java.io.ByteArrayInputStream;

public class LoginPage {

    private final WebDriver driver;

    private static final Logger logger = LogManager.getLogger(LoginPage.class);

    // Locators
    private final By myAccountDropdown = By.cssSelector("a[title='My Account']");
    private final By loginOption = By.linkText("Login");
    private final By emailField = By.id("input-email");
    private final By passwordField = By.id("input-password");
    private final By loginButton = By.cssSelector("input[value='Login']");
    private final By warningMessage = By.cssSelector(".alert.alert-danger");

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void goToLoginPage() {
        Allure.step("Clicking My Account dropdown");
        logger.info("Clicking My Account dropdown...");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.elementToBeClickable(myAccountDropdown)).click();
        Allure.step("Clicking Login option");
        logger.info("Clicking Login option...");
        wait.until(ExpectedConditions.elementToBeClickable(loginOption)).click();
        byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        Allure.addAttachment("Login Page", new ByteArrayInputStream(screenshot));
    }

    public void enterEmail(String email) {
        Allure.step("Entering email: " + email);
        logger.info("Entering email: " + email);
        driver.findElement(emailField).sendKeys(email);
        byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        Allure.addAttachment("Entered Email", new ByteArrayInputStream(screenshot));
    }

    public void enterPassword(String password) {
        Allure.step("Entering password");
        logger.info("Entering password.");
        driver.findElement(passwordField).sendKeys(password);
        byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        Allure.addAttachment("Entered Password", new ByteArrayInputStream(screenshot));
    }

    public void clickLogin() {
        Allure.step("Clicking login button");
        logger.info("Clicking login button.");
        driver.findElement(loginButton).click();
        byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        Allure.addAttachment("Clicked Login", new ByteArrayInputStream(screenshot));
    }

    public String getWarningMessage() {
        Allure.step("Checking for warning message");
        logger.info("Waiting for warning message to appear.");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String message = wait.until(ExpectedConditions
                .visibilityOfElementLocated(warningMessage)).getText();
        logger.info("Warning message: " + message);
        byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        Allure.addAttachment("Warning Message", new ByteArrayInputStream(screenshot));
        return message;
    }
}