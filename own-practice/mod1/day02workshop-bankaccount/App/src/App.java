public class App {
    public static void main(String[] args) throws Exception {
        
        BankAccount ba1 = new BankAccount("Jon", 500.00);
        String jonNum = ba1.getAccountNumber();
        System.out.println("Jon account num: " + jonNum);
        ba1.deposit(500.00);
        ba1.withdraw(900.00);
        FixedDepositAccount fa1 = new FixedDepositAccount("Kay", 100.00, 5.0);
        fa1.getBalance();  
        testInterestChangeOnce();
    }


    private static void testInterestChangeOnce() {
        FixedDepositAccount account = new FixedDepositAccount("John Doe", 1000.0);
        try {
            account.setInterest(4.0);
            System.out.println("Interest set to 4%");
            account.setInterest(5.0); // Attempt to set interest rate again
            System.out.println("Interest set to 5%"); // This line won't be reached
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage()); // Print the error message
        }
    }
}
