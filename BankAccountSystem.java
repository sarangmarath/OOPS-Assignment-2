import java.util.*;

class BankAccount {
    String accountHolder;
    int accountNumber;
    double balance;

    // Static counter for assigning unique account numbers
    static int nextAccountNumber = 1001;

    // Default constructor 
    BankAccount() {
        this.accountHolder = "Unknown";
        this.accountNumber = nextAccountNumber++;
        this.balance = 0.0;
    }

    //Constructor with name
    BankAccount(String accountHolder) {
        this.accountHolder = accountHolder;
        this.accountNumber = nextAccountNumber++;
        this.balance = 0.0;
    }

    //Constructor with name and initial balance
    BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.accountNumber = nextAccountNumber++;
        this.balance = balance;
    }

    // Deposit method
    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: Rs. " + amount);
        } else {
            System.out.println("Deposit amount must be positive!");
        }
    }

    // Withdraw method
    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: Rs. " + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }

    // Display 
    void displayAccount() {
        System.out.println("----- Account Details -----");
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: Rs. " + balance);
        System.out.println("---------------------------");
    }
}

public class BankAccountSystem {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount();
        BankAccount acc2 = new BankAccount("Alice");
        BankAccount acc3 = new BankAccount("Bob", 5000.0);

        acc1.deposit(1000);
        acc1.withdraw(500);
        acc1.displayAccount();

        acc2.deposit(2000);
        acc2.withdraw(2500); 
        acc2.displayAccount();

        acc3.deposit(1500);
        acc3.withdraw(2000);
        acc3.displayAccount();
    }
}



