class Account {
    // Static variable: one common rate shared by all accounts
    static double interestRate = 6.0;

    // Instance variables: each account has its own
    int accountNumber;
    double balance;

    // Constructor
    Account(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Static method: revise the common rate
    static void setInterestRate(double newRate) {
        interestRate = newRate;
    }

    // Static method: calculate interest for a given account (passed as parameter)
    static double calculateInterest(Account acc) {
        return acc.balance * interestRate / 100;
    }

    // Instance method: print one account's details
    void display() {
        System.out.println("Account No    : " + accountNumber);
        System.out.println("Balance       : " + balance);
        System.out.println("Interest Rate : " + interestRate + "%");
        System.out.println("Interest      : " + Account.calculateInterest(this));
    }
}

public class Main {
    public static void main(String[] args) {
        Account a1 = new Account(1001, 10000);
        Account a2 = new Account(1002, 20000);
        Account a3 = new Account(1003, 50000);

        System.out.println("Interest rate: 6%");
        a1.display();
        a2.display();
        a3.display();

        // Change the rate ONCE, using the class name
        Account.setInterestRate(8.0);

        System.out.println("After revising rate to 8%");
        a1.display();
        a2.display();
        a3.display();

        // New account created after the change
        Account a4 = new Account(1004, 30000);
        System.out.println("New account (also uses 8%)");
        a4.display();

        // Interest calculated without creating any extra account object
        System.out.println("Interest for a1 using static method: "
                + Account.calculateInterest(a1));
    }
}