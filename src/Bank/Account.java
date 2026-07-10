package Bank;

public abstract class Account implements BankOperations {

    protected int accountNumber;
    protected double balance;

    public Account(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Method Overloading
    public void deposit(int amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit Successful");
        } else {
            System.out.println("Invalid Amount");
        }
    }

    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit Successful");
        } else {
            System.out.println("Invalid Amount");
        }
    }

    @Override
    public void checkBalance() {
        System.out.println("Balance = " + balance);
    }

    public abstract void calculateInterest();

    @Override
    public String toString() {
        return "Account Number : " + accountNumber +
                "\nBalance : " + balance;
    }
}