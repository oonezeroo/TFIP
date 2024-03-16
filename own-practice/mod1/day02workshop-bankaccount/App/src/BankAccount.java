import java.sql.Date;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class BankAccount {

    private final String accountHolderName;
    private final String accountNumber;
    private double accountBalance;
    private List<String> transanction;
    private boolean isActive;
    private Date accountCreationDate;
    private Date accountClosingDate;



    // account holder attr in string, must be final
    // account num attr in string 
    // account balance attr float
    // transanction attr in list of string
    // account status attr close in boolean
    // account creation date
    // account closing date

    
    public BankAccount(String accountHolderName) {
        this.accountHolderName = accountHolderName;
        this.accountBalance = 0.0;
        this.accountNumber = generateRandomNum();
        this.isActive = true;
        if (transanction == null) {
            transanction = new ArrayList<>();
        }
        
    }



    public BankAccount(String accountHolderName, double accountBalance) {
        this.accountHolderName = accountHolderName;
        this.accountBalance = accountBalance;
        this.accountNumber = generateRandomNum();
        this.isActive = true;
        if (transanction == null) {
            transanction = new ArrayList<>();
        }
    }

    // first constructor has a single parameter which is the account holder’s name. Initialize the balance to 0
    // The second constructor has 2 parameters; the first is the account holder’s name and the second is the initial account balance.


    private String generateRandomNum() {
        int min = 100000000;
        int max = 200000000;
        int randomInt = (int)Math.floor(Math.random() * (max - min + 1) + min);
        String accountNumber = Integer.toString(randomInt);
        return accountNumber;
    }

    public String getAccountNumber() {
        return accountNumber;
    }


    public void deposit(double amount){
         if (isActive && amount > 0.0) {
            this.accountBalance = this.accountBalance + amount;
            LocalDateTime currentDate = LocalDateTime.now();
            System.out.printf("deposit %,.2f on %ta %te, %tY %tT %tp \n", amount, currentDate, currentDate, currentDate, currentDate, currentDate);
            String log = "deposit " + String.valueOf(amount) + currentDate.toString();
            transanction.add(log);
         } else {
            throw new IllegalArgumentException("Account not active or your deposit amount is invalid.");
         }
        
         System.out.println("account bal after deposit: " + accountBalance);
        }
    public void withdraw(double amount){
        if (isActive && amount > 0.0 && this.accountBalance >= amount) {
            this.accountBalance = this.accountBalance - amount;
            LocalDateTime currentDate = LocalDateTime.now();
            System.out.printf("withdrawn %,.2f on %ta %te, %tY %tT %tp \n", amount, currentDate, currentDate, currentDate, currentDate, currentDate);
            String log = "withdrawn " + String.valueOf(amount) + currentDate.toString();
            transanction.add(log);
        } else {
            throw new IllegalArgumentException("Account not active or your deposit amount is invalid or your account has not enough money");
        }
        System.out.println("account bal after withdrawing: " + accountBalance);
    }

    // method to generate random account num
    // deposit method added to transanction list e.g. deposit $100 at date time, only positive, if incorrect amt or account closed, throw illegal arg exception
    // withdraw $100 is added at date time. only positive, if incorrect amt or account closed, throw illegal arg exception



    public String getAccountHolderName() {
        return accountHolderName;
    }



    public double getAccountBalance() {
        return accountBalance;
    }



    public void setAccountBalance(double accountBalance) {
        this.accountBalance = accountBalance;
    }



    public List<String> getTransanction() {
        return transanction;
    }



    public void setTransanction(List<String> transanction) {
        this.transanction = transanction;
    }



    public boolean isActive() {
        return isActive;
    }



    public void setActive(boolean isActive) {
        this.isActive = isActive;
    }



    public Date getAccountCreationDate() {
        return accountCreationDate;
    }



    public void setAccountCreationDate(Date accountCreationDate) {
        this.accountCreationDate = accountCreationDate;
    }



    public Date getAccountClosingDate() {
        return accountClosingDate;
    }



    public void setAccountClosingDate(Date accountClosingDate) {
        this.accountClosingDate = accountClosingDate;
    }

    



}

