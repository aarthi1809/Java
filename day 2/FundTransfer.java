class FundTransfer {

    double balance = 50000;

    // 1. NEFT Transfer
    void transferFund(long accountNo, double amount) {

        if (amount <= balance) {
            balance -= amount;
            System.out.println("NEFT Transfer Successful");
            System.out.println("Transaction Fee: Rs.0");
            System.out.println("Remaining Balance: " + balance);
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    // 2. UPI Transfer
    void transferFund(String upiId, double amount) {

        if (amount > 100000) {
            System.out.println("UPI Transfer Rejected");
            System.out.println("Maximum Limit is Rs.1 Lakh");
        } else if (amount <= balance) {
            balance -= amount;
            System.out.println("UPI Transfer Successful");
            System.out.println("Remaining Balance: " + balance);
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    // 3. IMPS Transfer
    void transferFund(long accountNo, double amount,
                      boolean isImmediate) {

        if (isImmediate) {

            double fee = 5 + (amount * 0.01);

            if (amount + fee <= balance) {
                balance -= (amount + fee);

                System.out.println("IMPS Transfer Successful");
                System.out.println("Transaction Fee: " + fee);
                System.out.println("Remaining Balance: " + balance);
            } else {
                System.out.println("Insufficient Balance");
            }

        } else {
            transferFund(accountNo, amount);
        }
    }

    // 4. Mobile Wallet Transfer
    void transferFund(String mobileNo, int amount) {

        if (amount <= balance) {
            balance -= amount;
            System.out.println("Mobile Wallet Transfer Successful");
            System.out.println("Remaining Balance: " + balance);
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    public static void main(String args[]) {

        FundTransfer obj = new FundTransfer();

        obj.transferFund(123456789L, 5000.0);

        obj.transferFund("abinaya@upi", 2000.0);

        obj.transferFund(123456789L, 3000.0, true);

        obj.transferFund("9876543210", 1000);
    }
}