
package banking;

public class Main {

    public static void main(String[] args) {

        // Creating two bank accounts using parameterised constructors
        bankAccount account1 = new bankAccount(
            "ACC1001", "Francis David", "Savings", 10000
        );

        bankAccount account2 = new bankAccount(
            "ACC1002", "John Kamau", "Current", 20000
        );

        // Creating an account using the default constructor
        bankAccount account3 = new bankAccount();

        // Accessing information using getters
        System.out.println("Account Holder: " +
                           account1.getAccountHolder());

        System.out.println("Account Number: " +
                           account1.getAccountNumber());

        System.out.println("Balance: KSh " +
                           account1.getBalance());

        // Modifying information using setters
        account1.setAccountHolder("Francis Nganga");
        account1.setAccountType("Current");

        // Depositing money
        account1.deposit(5000);

        // Withdrawing money
        account1.withdraw(2000);

        // Testing invalid transactions
        account1.deposit(-500);
        account1.withdraw(-100);
        account1.withdraw(50000);

        // Displaying all account details
        account1.displayAccountDetails();
        account2.displayAccountDetails();
        account3.displayAccountDetails();
    }
}
