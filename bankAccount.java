
package banking;

import java.util.HashSet;
import java.util.Set;

public class bankAccount {

    // Attributes
    private static int accountCounter = 1001;
    private static Set<String> accountNumbers = new HashSet<>();

    private final String accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;

    // Generate a unique default account number
    private static String generateAccountNumber() {
        String number;

        do {
            number = "ACC" + accountCounter++;
        } while (accountNumbers.contains(number));

        return number;
    }

    // Default constructor
    public bankAccount() {
        this(generateAccountNumber(), "Default Holder", "Savings", 0.0);
    }

    // Parameterised constructor
    public bankAccount(String accountNumber, String accountHolder,
                       String accountType, double balance) {

        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number cannot be empty");
        }

        if (accountNumbers.contains(accountNumber)) {
            throw new IllegalArgumentException("Account number already exists");
        }

        if (accountHolder == null || accountHolder.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder cannot be empty");
        }

        if (accountType == null ||
            (!accountType.equalsIgnoreCase("Savings") &&
             !accountType.equalsIgnoreCase("Current"))) {
            throw new IllegalArgumentException("Invalid account type");
        }

        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative");
        }

        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.accountType = accountType;
        this.balance = balance;

        accountNumbers.add(accountNumber);
    }

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    // Setters
    public void setAccountHolder(String accountHolder) {
        if (accountHolder != null && !accountHolder.trim().isEmpty()) {
            this.accountHolder = accountHolder;
        } else {
            System.out.println("Invalid account holder name");
        }
    }

    public void setAccountType(String accountType) {
        if (accountType != null &&
            (accountType.equalsIgnoreCase("Savings") ||
             accountType.equalsIgnoreCase("Current"))) {
            this.accountType = accountType;
        } else {
            System.out.println("Invalid account type");
        }
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful: KSh " + amount);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal must be positive");
        } else if (amount > balance) {
            System.out.println("Insufficient balance");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful: KSh " + amount);
        }
    }

    // Display account details
    public void displayAccountDetails() {
        System.out.println("\n----- BANK ACCOUNT DETAILS -----");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: KSh " + balance);
        System.out.println("--------------------------------");
    }
}
