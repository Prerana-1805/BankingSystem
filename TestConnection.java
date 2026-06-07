package util;
 

import java.sql.Connection;

public class TestConnection {
    public static void main(String[] args) {
        System.out.println("[Checkpoint 1] Program started. Attempting to call DBConnection...");
        
        try {
        	Connection conn = DBConnection.getConnection(); 
            System.out.println("[Checkpoint 2] DBConnection.getConnection() finished running.");
            
            if (conn != null) {
                System.out.println("🎉 Success! Java successfully connected to MySQL.");
                conn.close(); 
            } else {
                System.out.println("⚠️ Connection returned null without throwing an exception.");
            }
        } catch (Throwable e) {
            System.out.println("💥 An error caught manually:");
            e.printStackTrace();
        }
    }
}