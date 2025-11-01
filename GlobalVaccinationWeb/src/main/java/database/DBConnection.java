package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String databaseURL = "jdbc:sqlite:who2.db";
    public static Connection connect() {
        try {
            return DriverManager.getConnection(databaseURL);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
