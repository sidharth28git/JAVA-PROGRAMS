package Bank;

public class Main {

    public static void main(String[] args) {

        Customer customer = new Customer("C101", "Sidharth Tamang");

        System.out.println("Customer Registered Successfully");

        // Runtime Polymorphism
        Account account = new SavingsAccount(100101, 50000);

        System.out.println("Account Created Successfully");

        account.deposit(5000);

        account.checkBalance();

        account.withdraw(3000);

        account.checkBalance();

        account.calculateInterest();

        System.out.println(account);

        // Search account
        if (account.accountNumber == 100101) {
            System.out.println("Account Found");
        }

        // Transaction Receipt
        System.out.println("\n----- Transaction Receipt -----");
        System.out.println("Customer ID   : " + customer.getCustomerId());
        System.out.println("Customer Name : " + customer.getCustomerName());
        System.out.println("Account No    : " + account.accountNumber);
        System.out.println("Balance       : " + account.balance);
    }
}