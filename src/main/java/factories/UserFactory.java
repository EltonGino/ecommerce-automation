package factories;

import com.github.javafaker.Faker;
import models.User;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UserFactory {
    private static final String DB_URL = "jdbc:sqlite:users.db";

    public static User generateAndStoreUser() {
        Faker faker = new Faker();

        String firstName = faker.name().firstName();
        String lastName = faker.name().lastName();
        String email = faker.internet().emailAddress();
        String phone = faker.phoneNumber().cellPhone();
        String password = faker.internet().password(8, 16);

        User user = new User(firstName, lastName, email, phone, password);
        storeUserInDatabase(user);
        return user;
    }

    private static void storeUserInDatabase(User user) {
        try (Connection conn = DriverManager.getConnection(DB_URL)) {
            String createTableSQL = """
                CREATE TABLE IF NOT EXISTS users (
                    firstName TEXT,
                    lastName TEXT,
                    email TEXT,
                    phone TEXT,
                    password TEXT
                )
            """;
            String insertSQL = "INSERT INTO users (firstName, lastName, email, phone, password) VALUES (?, ?, ?, ?, ?)";

            try (PreparedStatement createStmt = conn.prepareStatement(createTableSQL)) {
                createStmt.execute();
            }

            try (PreparedStatement pstmt = conn.prepareStatement(insertSQL)) {
                pstmt.setString(1, user.getFirstName());
                pstmt.setString(2, user.getLastName());
                pstmt.setString(3, user.getEmail());
                pstmt.setString(4, user.getPhone());
                pstmt.setString(5, user.getPassword());
                pstmt.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}