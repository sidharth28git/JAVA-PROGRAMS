package Bank;

public class SavingsAccount extends Account {

    final double MIN_BALANCE = 1000;

    public SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid Amount");
        }
        else if (balance - amount < MIN_BALANCE) {
            System.out.println("Minimum Balance Required");
        }
        else {
            balance -= amount;
            System.out.println("Withdrawal Successful");
        }
    }

    @Override
    public void calculateInterest() {

        double interest = balance * 0.04;
        System.out.println("Interest = " + interest);

    }
}