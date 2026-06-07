package dao;

import util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AccountDAO {

    // 1. CREATE: Insert a new account into the database
    public void createAccount(String name, double initialBalance) {
        String sql = "INSERT INTO accounts (customer_name, balance) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, name);
            pstmt.setDouble(2, initialBalance);
            pstmt.executeUpdate();
            System.out.println("🎉 Account created successfully in database for " + name + "!");
            
        } catch (SQLException e) {
            System.err.println("❌ Failed to create account.");
            e.printStackTrace();
        }
    }

    // 2. READ: Query database for account specifics
    public void getAccountDetails(int accountNumber) {
        String sql = "SELECT * FROM accounts WHERE account_number = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, accountNumber);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    System.out.println("\n--- Account Details ---");
                    System.out.println("Account Number: " + rs.getInt("account_number"));
                    System.out.println("Customer Name : " + rs.getString("customer_name"));
                    System.out.println("Current Balance: ₹" + rs.getDouble("balance"));
                } else {
                    System.out.println("❌ No account found matching account number: " + accountNumber);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 3. UPDATE: Alter customer details
    public void updateCustomerName(int accountNumber, String newName) {
        String sql = "UPDATE accounts SET customer_name = ? WHERE account_number = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, newName);
            pstmt.setInt(2, accountNumber);
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                System.out.println("🎉 Account Holder name updated to: " + newName);
            } else {
                System.out.println("❌ Update failed. Account number does not exist.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 4. DELETE: Erase account row
    public void deleteAccount(int accountNumber) {
        String sql = "DELETE FROM accounts WHERE account_number = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, accountNumber);
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                System.out.println("🗑️ Account " + accountNumber + " closed permanently.");
            } else {
                System.out.println("❌ Deletion failed. Account number does not exist.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}