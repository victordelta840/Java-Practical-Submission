Problem Statement 4 :
4. ATM Machine Simulation (Custom Exception): Develop a Java program to simulate an ATM machine. Implement operations like withdrawal, deposit, and balance inquiry. Throw a custom exception InsufficientBalanceException if the user tries to withdraw more than the balance. Demonstrate checked and unchecked exceptions. Also display the count of the users who used ATM to perform transaction. (Use concept of Encapsulation (Class, objects, methods) for creation of Account class, static data member, static block and static method).

Code :
import java.util.Scanner;


class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

class Account {
    private final String accountNumber;
    private double balance;
    private static int totalUsers = 0;

    
    static {
        System.out.println("ATM System Initialized Successfully.");
    }

    
    public Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        totalUsers++;
    }

   
    public static int getTotalUsers() {
        return totalUsers;
    }

    
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero.");
        }
        balance += amount;
        System.out.println("Deposited successfully: " + amount);
    }

   
    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance. Withdrawal failed.");
        }
        balance -= amount;
        System.out.println("Withdrawn successfully: " + amount);
    }

   
    public void checkBalance() {
        System.out.println("Account Number: " + accountNumber + " | Balance: " + balance);
    }
}

public class ATMSimulation {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("=== CREATE YOUR ATM ACCOUNT ===");
            System.out.print("Enter Account Number: ");
            String accNum = scanner.nextLine();
            
            System.out.print("Enter Initial Balance: ");
            double initialBalance = scanner.nextDouble();
            
            
            Account userAccount = new Account(accNum, initialBalance);
            System.out.println("Account created successfully for " + accNum + "!\n");
            
            int choice;
            do {
                System.out.println("\n===== ATM MENU =====");
                System.out.println("1. Check Balance");
                System.out.println("2. Deposit Money");
                System.out.println("3. Withdraw Money");
                System.out.println("4. Show Total ATM Users");
                System.out.println("5. Exit");
                System.out.print("Enter your choice (1-5): ");
                
                choice = scanner.nextInt();
                
                switch (choice) {
                    case 1 -> userAccount.checkBalance();
                        
                    case 2 -> {
                        System.out.print("Enter amount to deposit: ");
                        double depositAmount = scanner.nextDouble();
                        try {
                            userAccount.deposit(depositAmount); 
                        } catch (IllegalArgumentException e) {
                            System.out.println("Caught Unchecked Exception: " + e.getMessage());
                        }
                    }
                        
                    case 3 -> {
                        System.out.print("Enter amount to withdraw: ");
                        double withdrawAmount = scanner.nextDouble();
                        try {
                            userAccount.withdraw(withdrawAmount); 
                        } catch (InsufficientBalanceException e) {
                            System.out.println("Caught Checked Exception: " + e.getMessage());
                        } catch (IllegalArgumentException e) {
                            System.out.println("Caught Unchecked Exception: " + e.getMessage());
                        }
                    }
                        
                    case 4 -> System.out.println("Total users who initialized accounts in the ATM: " + Account.getTotalUsers());
                        
                    case 5 -> System.out.println("Thank you for using the ATM. Goodbye!");
                        
                    default -> System.out.println("Invalid choice! Please select an option between 1 and 5.");
                }
            } while (choice != 5);
        }
    }
}
