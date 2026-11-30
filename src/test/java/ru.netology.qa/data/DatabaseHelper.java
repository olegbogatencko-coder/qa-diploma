package ru.netology.qa.data;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseHelper {
    // Берем креды из переменных окружения, если их нет — используем значения по умолчанию
    private static final String DB_URL = System.getenv().getOrDefault("DB_URL", "jdbc:mysql://localhost:3306/app");
    private static final String USER = System.getenv().getOrDefault("DB_USER", "app");
    private static final String PASS = System.getenv().getOrDefault("DB_PASS", "pass");

    // Метод для очистки таблиц
    public static void clearTables() {
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             Statement stmt = conn.createStatement()) {
            stmt.execute("DELETE FROM payment_entity;");
            stmt.execute("DELETE FROM credit_request_entity;");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static String getLastPaymentStatus() {
        String status = null;
        String query = "SELECT status FROM payment_entity ORDER BY created DESC LIMIT 1;";
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            if (rs.next()) {
                status = rs.getString("status");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return status;
    }

    public static String getLastCreditStatus() {
        String status = null;
        String query = "SELECT status FROM credit_request_entity ORDER BY created DESC LIMIT 1;";
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            if (rs.next()) {
                status = rs.getString("status");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return status;
    }
}