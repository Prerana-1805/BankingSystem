package service;

import util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BankingService {

    public void transferFunds(int senderId, int receiverId, double amount) {
        String withdrawSql = "UPDATE accounts SET balance = balance - ? WHERE account_number = ?";
        String depositSql = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";
        
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            
            // Turn off auto-commit to start a transaction block manually
            conn.setAutoCommit(false);
            
            // 1. Execute Withdrawal
            try (PreparedStatement withdrawStmt = conn.prepareStatement(withdrawSql)) {
                withdrawStmt.setDouble(1, amount);
                withdrawStmt.setInt(2, senderId);
                int rows = withdrawStmt.executeUpdate();
                if (rows == 0) throw new SQLException("Sender account not found.");
            }
            
            // 2. Execute Deposit
            try (PreparedStatement depositStmt = conn.prepareStatement(depositSql)) {
                depositStmt.setDouble(1, amount);
                depositStmt.setInt(2, receiverId);
                int rows = depositStmt.executeUpdate();
                if (rows == 0) throw new SQLException("Receiver account not found.");
            }
            
            // If both statements pass without failing the CHECK constraint, save permanently!
            conn.commit();
            System.out.println("🎉 Transfer Successful! ₹" + amount + " moved from Acc " + senderId + " to Acc " + receiverId);
            
        } catch (SQLException e) {
            System.err.println("💥 Transaction failed! Initiating rollback process safety protocols...");
            if (conn != null) {
                try {
                    conn.rollback(); // Undo everything if check constraint balance goes < 0
                    System.err.println("🔄 Rollback successful. Database state safe.");
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            e.printStackTrace();
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}