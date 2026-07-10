package Bank;

public class FixedDepositAccount extends Account {

    public FixedDepositAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void withdraw(double amount) {

        System.out.println("Withdrawal Not Allowed");

    }

    @Override
    public void calculateInterest() {

        double interest = balance * 0.07;
        System.out.println("Interest = " + interest);

    }
}