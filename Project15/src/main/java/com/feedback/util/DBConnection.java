package com.feedback.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String url =
            "jdbc:oracle:thin:@localhost:1521/XEPDB1";

    private static final String user = "system";
    private static final String pass = "1234";

    public static Connection getConnection() {

        Connection con = null;

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");

            con = DriverManager.getConnection(url, user, pass);

            if (con != null) {
                System.out.println("Database Connected Successfully");
            }

        } catch (Exception e) {
            System.out.println("Database Connection Failed!");
            e.printStackTrace();
        }

        return con;
    }
}