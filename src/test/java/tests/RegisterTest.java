package tests;

import factories.UserFactory;
import models.User;
import org.junit.jupiter.api.Test;

public class RegisterTest {

    @Test
    public void testUserRegistration() {
        User user = UserFactory.generateAndStoreUser();
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.goToRegisterPage(); // This is optional, depending on your implementation
        registerPage.fillForm(user.getFirstName(), user.getLastName(), user.getEmail(), user.getPhone(), user.getPassword());
        registerPage.submit();

        // Example assertion (you can improve this depending on app behavior)
        String confirmation = registerPage.getSuccessMessage();
        assertThat(confirmation).contains("Your Account Has Been Created!");

        System.out.println("Usuário gerado e registrado com sucesso: " + user.getEmail());
    }
}
