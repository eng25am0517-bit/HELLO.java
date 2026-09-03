import java.util.Scanner;

public class StudentBankAccountSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // --- ACCOUNT CREATION ---
        System.out.println("========== STUDENT BANK SYSTEM ==========");
        
        System.out.print("Enter Student Name: ");
        String studentName = scanner.nextLine();
        
        System.out.print("Enter Student ID: ");
        String studentId = scanner.nextLine();
        
        System.out.print("Enter Account Number: ");
        String accountNumber = scanner.nextLine();
        
        double balance = 0.0;
        
        // Input validation for initial deposit
        while (true) {
            System.out.print("Enter Initial Deposit: ");
            balance = scanner.nextDouble();
            if (balance > 0) {
                break;
            } else {
                System.out.println("Initial deposit amount must be > ₹0. Please try again.");
            }
        }
        
        System.out.println("Account created successfully!\n");

        // --- MAIN MENU LOOP ---
        boolean exitSystem = false;
        
        while (!exitSystem) {
            System.out.println("========== STUDENT BANK SYSTEM ==========");
            System.out.println("1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Check Balance");
            System.out.println("4. Display Account Details");
            System.out.println("5. Calculate Interest");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            
            int choice = scanner.nextInt();
            
            switch (choice) {
                case 1:
    // Deposit Money with input safety
    System.out.print("Enter deposit amount: ");
    
    // Check if the next input is actually a valid number
    if (scanner.hasNextDouble()) {
        double deposit = scanner.nextDouble();
        if (deposit > 0) {
            balance += deposit;
            System.out.println("₹" + deposit + " deposited successfully.");
            System.out.println("Current Balance: ₹" + balance);
        } else {
            System.out.println("Error: Amount must be greater than ₹0.");
        }
    } else {
        // Clear invalid token (like letters or '₹') from the buffer
        String invalidInput = scanner.next();
        System.out.println("Error: '" + invalidInput + "' is not a valid numeric amount. Do not include currency symbols.");
    }
    break;
                    
                case 2:
                    // Withdraw Money
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawal = scanner.nextDouble();
                    if (withdrawal > 0) {
                        if (withdrawal <= balance) {
                            balance -= withdrawal;
                            System.out.println("Withdrawal successful.");
                            System.out.println("Current Balance: ₹" + balance);
                        } else {
                            System.out.println("Error: Insufficient balance.");
                        }
                    } else {
                        System.out.println("Amount must be > ₹0.");
                    }
                    break;
                    
                case 3:
                    // Check Balance
                    System.out.println("Current Balance: ₹" + balance);
                    break;
                    
                case 4:
                    // Display Account Details
                    System.out.println("Student Name : " + studentName);
                    System.out.println("Student ID   : " + studentId);
                    System.out.println("Account No   : " + accountNumber);
                    System.out.println("Balance      : ₹" + balance);
                    break;
                case 5:
                    // Calculate Interest
                    System.out.print("Enter number of years: ");
                    double time = scanner.nextDouble();
                    double rate = 5.0; // 5% annual interest rate
                    
                    double interest = (balance * rate * time) / 100;
                    double expectedBalance = balance + interest;
                    
                    System.out.println("Interest earned: ₹" + interest);
                    System.out.println("New balance (balance + interest): ₹" + expectedBalance);
                    break;
                    
                case 6:
                    // Exit
                    System.out.println("Thank you for using Student Bank System!");
                    exitSystem = true;
                    break;
                    
                default:
                    // Invalid choice handler
                    System.out.println("Invalid choice. Please select a valid menu option.");
            }
            System.out.println(); // Print a blank line for better readability
        }
        
        scanner.close();
    }
}