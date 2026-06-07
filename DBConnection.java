package util;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // 1. Database URL: 'localhost' means your machine, '3306' is the port, 'banking_system1' is your DB
    private static final String URL = "jdbc:mysql://localhost:3306/banking_system1";
    private static final String USER = "root";
    
    // 2. REPLACE THIS with the actual root password you chose during installation!
    private static final String PASSWORD = "Putti@2003"; 

    public static Connection getConnection() throws SQLException {
        // 3. Returns a live connection object to run your queries
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}