public class FixedDepositAccount extends BankAccount {
    private double interest;
    private double duration;

    public FixedDepositAccount(String accountHolderName, double accountBalance) {
        super(accountHolderName, accountBalance);
    }

    public FixedDepositAccount(String accountHolderName, double accountBalance, double interest) {
        super(accountHolderName, accountBalance);
        this.interest = interest;
    }

    public FixedDepositAccount(String accountHolderName, double accountBalance, double duration, double interest) {
        super(accountHolderName, accountBalance);
        this.duration = duration;
        this.interest = interest;
    }

    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            double interestAmount = (amount * this.interest) / 100;
            double totalAmount = amount + interestAmount;
            super.deposit(totalAmount);  // Call the deposit method of the parent class
            System.out.println("Deposit successful. Total amount deposited: " + totalAmount);
        } else {
            System.err.println("Invalid deposit amount");
        }
    }

    @Override
    public void withdraw(double amount) {
        System.err.println("operations not allowed");
    }

    public void showBalance() {
        System.out.println("account no: " + getAccountNumber());
        System.out.println("account holder: " + getAccountHolderName());
        System.out.println("computer balance with interest: " + this.getAccountBalance() + (100 + this.interest) / 100);
    }

    public double getInterest() {
        return interest;
    }

    public void setInterest(double interest) {
        this.interest = interest;
    }

    public double getDuration() {
        return duration;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }
}