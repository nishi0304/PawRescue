package PawRescue.util;

import java.sql.Connection;
import java.sql.SQLException;

public class TestDBConnection {

    public static void main(String[] args) {

        Connection c = null;

        try {
            c = DBUtil.openConnection();   // 🔥 Make sure this method is static

            if (c != null) {
                System.out.println("✅ Connected to database successfully!");
                System.out.println("Connection object: " + c);
            } else {
                System.out.println("❌ Connection failed!");
            }

        } catch (Exception e) {
            System.out.println("❌ Error while connecting to DB:");
            e.printStackTrace();
        } finally {
            // 🔥 Properly close connection
            if (c != null) {
                try {
                    c.close();
                    System.out.println("🔒 Connection closed.");
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
