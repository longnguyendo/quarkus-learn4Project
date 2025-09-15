package com.example.ecommerce_Java;

import java.sql.Connection;
import java.sql.DriverManager;

public class TestConnection {
    public static void main(String[] args) {
        String url = "jdbc:mariadb://localhost:3306/shop";
        String user = "root";
        String password = "new_password";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            if (conn != null) {
                System.out.println("✅ Kết nối thành công!");
            }
        } catch (Exception e) {
            System.out.println("a"+ e);
        }
    }
}
