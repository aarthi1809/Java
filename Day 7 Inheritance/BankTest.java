class BankAccount {
    int accountNumber;
    String holderName;
    double balance;

    // Parameterized constructor
    BankAccount(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    // Copy constructor: makes a duplicate of another account
    BankAccount(BankAccount other) {
        this.accountNumber = other.accountNumber;
        this.holderName = other.holderName;
        this.balance = other.balance;
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdraw: " + amount + " | Balance: " + balance);
        } else {
            System.out.println("Rejected: insufficient balance");
        }
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {
    double interestRate;
    double minBalance;

    // Parameterized constructor
    SavingsAccount(int accountNumber, String holderName, double balance,
                   double interestRate, double minBalance) {
        super(accountNumber, holderName, balance);
        this.interestRate = interestRate;
        this.minBalance = minBalance;
    }

    // Copy constructor: duplicate of an existing savings account
    SavingsAccount(SavingsAccount other) {
        super(other);                       // parent copies number, name, balance
        this.interestRate = other.interestRate;
        this.minBalance = other.minBalance;
    }

    // Overriding: refuse if balance would drop below minimum
    void withdraw(double amount) {
        if (balance - amount >= minBalance) {
            balance = balance - amount;
            System.out.println("Withdrawn: " + amount + " | Balance: " + balance);
        } else {
            System.out.println("Rejected: balance cannot go below minimum " + minBalance);
        }
    }

    void creditInterest() {
        double interest = balance * interestRate / 100;
        balance = balance + interest;
        System.out.println("Interest credited: " + interest + " | Balance: " + balance);
    }

    void display() {
        super.display();
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Minimum Balance: " + minBalance);
    }
}

class BankTest {
    public static void main(String[] args) {
        SavingsAccount acc1 = new SavingsAccount(1001, "Meena", 10000, 5, 1000);

        // New account is an exact duplicate of acc1
        SavingsAccount acc2 = new SavingsAccount(acc1);

        System.out.println("Duplicate account details:");
        acc2.display();

        System.out.println("\nSuccessful withdrawal:");
        acc2.withdraw(2000);       // 10000 - 2000 = 8000 (>= 1000, allowed)

        System.out.println("\nRejected withdrawal:");
        acc2.withdraw(8000);       // 8000 - 8000 = 0 (< 1000, refused)

        System.out.println("\nCredit interest:");
        acc2.creditInterest();     // 8000 * 5 / 100 = 400

        System.out.println("\nOriginal account is unchanged:");
        acc1.display();
    }
}