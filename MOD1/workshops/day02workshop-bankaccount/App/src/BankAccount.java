import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;

// import java.util.UUID;
public class BankAccount {
    private final String accountHolderName;
    private final String accountNumber;
    private double accountBalance;
    private boolean isActive = true;
    private Date accountCreatingDate;
    private Date accountClosingDate;
    private List<String> transactions;

    // constructor
    public BankAccount(String accountHolderName) {
        // this.accountNo = UUID.randomUUID().toString();
        this.accountNumber = generateRandomAccountNo();
        this.accountHolderName = accountHolderName;
        this.accountBalance = 0.0;
        if (transactions == null) {
            transactions = new ArrayList<>();
        }
    }

    public BankAccount(String accountHolderName, double accountBalance) {
        this.accountHolderName = accountHolderName;
        this.accountNumber = generateRandomAccountNo();
        this.accountBalance = accountBalance;
        if (transactions == null) {
            transactions = new ArrayList<>();
        }
    }

    private String generateRandomAccountNo() {
        int startAsciNo = 66;
        int endAsciNo = 90;
        int accountNoLength = 10;
        Random rand = new Random();
        String accountNumber = "";
        for (int i = 0; i < accountNoLength; i++) {
            int randomValue = startAsciNo + (int) (rand.nextFloat() * (endAsciNo - startAsciNo + 1));
            accountNumber = accountNumber + (char) randomValue;
        }
        return accountNumber;
    }

    public void deposit(double amount) {
        if (isActive) {
            if (amount > 0.0) {
                this.accountBalance = this.accountBalance + amount;
                LocalDate currenDate = LocalDate.now();
                String log = "deposit " + String.valueOf(amount) + currenDate.toString();
                transactions.add(log);
            } else {
                throw new IllegalArgumentException("you cannot make negative deposit");
            }
        } else {
            throw new IllegalArgumentException("you cannot deposit to an inactive account");
        }
    }

    public void withdraw(double amount) {
        if (isActive) {
            if (accountBalance >= amount) {
                this.accountBalance = this.accountBalance + amount;
                LocalDate currenDate = LocalDate.now();
                String log = "withdraw " + String.valueOf(amount) + currenDate.toString();
                transactions.add(log);
            } else {
                throw new IllegalArgumentException("you cannot withdraw more than what you have");
            }
        } else {
            throw new IllegalArgumentException("you cannot withdraw from an inactive account");
        }
    }

    @Override
    public String toString() {
        return "BankAccount [accountHolderName=" + accountHolderName + ", accountNumber=" + accountNumber
                + ", accountBalance=" + accountBalance + ", isActive=" + isActive + ", accountCreatingDate="
                + accountCreatingDate + ", accountClosingDate=" + accountClosingDate + "]";
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getAccountBalance() {
        return accountBalance;
    }

    public void setAccountBalance(double accountBalance) {
        this.accountBalance = accountBalance;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean isActive) {
        this.isActive = isActive;
    }

    public Date getAccountCreatingDate() {
        return accountCreatingDate;
    }

    public void setAccountCreatingDate(Date accountCreatingDate) {
        this.accountCreatingDate = accountCreatingDate;
    }

    public Date getAccountClosingDate() {
        return accountClosingDate;
    }

    public void setAccountClosingDate(Date accountClosingDate) {
        this.accountClosingDate = accountClosingDate;
    }

    public void setTransactions(List<String> transactions) {
        this.transactions = transactions;
    }
}
