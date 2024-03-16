public class FixedDepositAccount extends BankAccount {
    private double interest = 3.0;
    private int duration = 6;
    private boolean interestChanged = true;
    private boolean durationChanged = true;



    public FixedDepositAccount(String accountHolderName, double accountBalance) {
        super(accountHolderName, accountBalance);
    }



    public FixedDepositAccount(String accountHolderName, double accountBalance, double interest) {
        super(accountHolderName, accountBalance);
        this.interest = interest;
    }



    public FixedDepositAccount(String accountHolderName, double accountBalance, double interest, double duration) {
        super(accountHolderName, accountBalance);
        setInterest(interest);
        setDuration(getDuration());
    }



    public double getBalance(){
        System.out.println("Holder: " + getAccountHolderName());
        System.out.println("account num: " + getAccountNumber());
        double currentBalance = this.getAccountBalance() * (100 + this.interest) / 100;
        System.out.println(currentBalance);
        return currentBalance;
    }

    @Override
    public void withdraw(double amount){
        System.out.println("not allowed to withdraw from a fixed deposit account");
    }


    @Override
    public void deposit(double amount){
        System.out.println("additional deposit not required");
    }

    public double getInterest() {
        return interest;
    }

    public void setInterest(double interest) {
        if (interestChanged) {
            throw new IllegalArgumentException("interest can only be changed once");
        } else {
            this.interest = interest;
        }
        
    }





    public int getDuration() {
        return duration;
    }



    public void setDuration(int duration) {
        if (durationChanged) {
            throw new IllegalArgumentException("duration can only be changed once");
        } else {
            this.duration = duration;
        }
    }
    
}
