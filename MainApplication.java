import dao.AccountDAO;      // Tells Java where to find the Account operations
import service.BankingService; // Tells Java where to find the money transfer code
import java.util.Scanner;

public class MainApplication {
    // ... rest of your code remains exactly the same ...
    public static void main(String[] args) {
        // Initializing our core data access and transaction layers
        AccountDAO accountDAO = new AccountDAO();
        BankingService bankingService = new BankingService();
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.println("\n===== JDBC BANKING SYSTEM =====");
            System.out.println("1. Create Account (CRUD: Create)");
            System.out.println("2. View Account Details (CRUD: Read)");
            System.out.println("3. Update Customer Name (CRUD: Update)");
            System.out.println("4. Transfer Money (Transaction Management)");
            System.out.println("5. Delete/Close Account (CRUD: Delete)");
            System.out.println("6. Exit Application");
            System.out.print("Choose an operational option: ");
            
            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter Customer Name: ");
                    scanner.nextLine(); // Clear scanner buffer
                    String name = scanner.nextLine();
                    System.out.print("Enter Initial Deposit Amount: ");
                    double deposit = scanner.nextDouble();
                    accountDAO.createAccount(name, deposit);
                    break;
                    
                case 2:
                    System.out.print("Enter Account Number to query: ");
                    int accNum = scanner.nextInt();
                    accountDAO.getAccountDetails(accNum);
                    break;
                    
                case 3:
                    System.out.print("Enter Account Number to edit: ");
                    int updateAcc = scanner.nextInt();
                    System.out.print("Enter New Legal Name: ");
                    scanner.nextLine(); // Clear scanner buffer
                    String newName = scanner.nextLine();
                    accountDAO.updateCustomerName(updateAcc, newName);
                    break;
                    
                case 4:
                    System.out.print("Enter Sender Account Number: ");
                    int sender = scanner.nextInt();
                    System.out.print("Enter Receiver Account Number: ");
                    int receiver = scanner.nextInt();
                    System.out.print("Enter Amount to Transfer: ");
                    double amount = scanner.nextDouble();
                    bankingService.transferFunds(sender, receiver, amount);
                    break;
                    
                case 5:
                    System.out.print("Enter Account Number to close: ");
                    int deleteAcc = scanner.nextInt();
                    accountDAO.deleteAccount(deleteAcc);
                    break;
                    
                case 6:
                    System.out.println("Thank you for using JDBC Banking System. Goodbye!");
                    scanner.close();
                    System.exit(0);
                    
                default:
                    System.out.println("Invalid entry. Please pick an option from 1 to 6.");
            }
        }
    }
}
