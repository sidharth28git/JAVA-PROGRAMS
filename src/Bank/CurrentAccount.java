package Bank;

public class CurrentAccount extends Account {

    public CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid Amount");
        }
        else {
            balance -= amount;
            System.out.println("Withdrawal Successful");
        }

    }

    @Override
    public void calculateInterest() {

        System.out.println("No Interest for Current Account");

    }
}