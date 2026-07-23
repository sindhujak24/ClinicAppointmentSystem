package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/clinic_management";

    private static final String USER = "root";

    private static final String PASSWORD = "your_password";

    public static Connection getConnection() {

        try {

            Connection connection =
                    DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("✅ Connected to MySQL Successfully!");

            return connection;

        } catch (SQLException e) {

            System.out.println("❌ Connection Failed!");
            e.printStackTrace();

            return null;

        }

    }

}