package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {
    private WebDriver driver;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    private By firstName = By.id("input-firstname");
    private By lastName = By.id("input-lastname");
    private By email = By.id("input-email");
    private By telephone = By.id("input-telephone");
    private By password = By.id("input-password");
    private By confirmPassword = By.id("input-confirm");
    private By agreeCheckbox = By.name("agree");
    private By continueButton = By.cssSelector("input[type='submit']");

    private By successMessage = By.cssSelector("#content h1");

    public void goToRegisterPage() {
        driver.get("https://opencart.abstracta.us/index.php?route=account/register");
    }

    public void fillForm(String fname, String lname, String mail, String phone, String pass) {
        driver.findElement(firstName).sendKeys(fname);
        driver.findElement(lastName).sendKeys(lname);
        driver.findElement(email).sendKeys(mail);
        driver.findElement(telephone).sendKeys(phone);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(confirmPassword).sendKeys(pass);
    }

    public void agreeToPrivacyPolicy() {
        driver.findElement(agreeCheckbox).click();
    }

    public void submitForm() {
        driver.findElement(continueButton).click();
    }

    public String getSuccessMessage() {
        return driver.findElement(successMessage).getText();
    }
}