package bank.dao;

import java.sql.Connection;
import java.sql.Statement;

public class FixCredentials {
    public static void main(String[] args) throws Exception {
        Database.createTables();
        try (Connection c = Database.getConnection(); Statement s = c.createStatement()) {
            int n = s.executeUpdate("UPDATE customers SET username = customer_id, "
                    + "password = 'pass1234' WHERE username IS NULL");
            System.out.println("Updated " + n + " customers");
        }
    }
}