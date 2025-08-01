package tests;

import core.DriverFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.junit5.AllureJunit5;

@ExtendWith(AllureJunit5.class)
public abstract class BaseTest {

    protected WebDriver driver;

    @BeforeEach
    public void setUp() {
        // You could also load this from config later
        DriverFactory.initDriver("chrome");
        driver = DriverFactory.getDriver();
        driver.get("https://opencart.abstracta.us/");
    }

    @AfterEach
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}