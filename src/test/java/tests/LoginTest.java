package tests;

import org.junit.jupiter.api.extension.ExtendWith;
import tests.BaseTest;
import pages.LoginPage;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import io.qameta.allure.junit5.AllureJunit5;
import io.qameta.allure.Allure;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.DisplayName;

@ExtendWith(AllureJunit5.class)
@Epic("Login Feature")
@Feature("Login Tests")
@Story("Invalid login with wrong credentials")
@DisplayName("Test invalid login with wrong credentials")
public class LoginTest extends BaseTest {

    @Test
    public void testInvalidLogin() {
        LoginPage loginPage = new LoginPage(driver);

        Allure.step("Go to login page", loginPage::goToLoginPage);
        Allure.step("Enter email", () -> loginPage.enterEmail("fakeuser@example.com"));
        Allure.step("Enter password", () -> loginPage.enterPassword("wrongpassword"));
        Allure.step("Click login", loginPage::clickLogin);

        String warning = loginPage.getWarningMessage();
        Allure.step("Check warning message", () ->
            assertThat(warning).contains("Warning: No match for E-Mail Address and/or Password.")
        );
    }
}