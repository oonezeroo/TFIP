public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Welcome to SDF Day02 Workshop Test");
        // Your code here...
        BankAccount ba1 = new BankAccount("Denny", 150.00);
        BankAccount ba2 = new BankAccount("Donny", 250.00);
        BankAccount ba3 = new BankAccount("Danny", 350.00);
        BankAccount ba4 = new BankAccount("Dunny");
        BankAccount ba5 = new BankAccount("Dinny");
        System.out.println(ba1.toString());
        System.out.println(ba2.toString());
        System.out.println(ba3.toString());
        System.out.println(ba4.toString());
        System.out.println(ba5.toString());
        ba4.deposit(300.00);
        ba4.toString();
        // ba5.withdraw(10.00);
        // ba5.toString();
        ba1.deposit(100.00);
        ba1.toString();
        ba2.withdraw(200);
        ba2.toString();
        FixedDepositAccount fa1 = new FixedDepositAccount("John", 7.00);
        // fa1.withdraw(100.00); // should not be allowed
        fa1.deposit(100.88);
        fa1.toString();
        fa1.showBalance();
        fa1.toString();
    }
}