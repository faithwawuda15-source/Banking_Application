package banking;

public class Main {
    public static void main(String[] args) {
        System.out.println("-----CREATING BANK ACCOUNTS----- ");
        
        //parameterised constructor
        BankAccount account1 = new BankAccount(1001.0, "Faith Wawuda", "Savings", 25000.00);
        
        //default constructor
        BankAccount account2 = new BankAccount();

        // Display initial details
        account1.displayAccountDetails();
        account2.displayAccountDetails();

        System.out.println("\n---MODIFYING ATTRIBUTES USING SETTERS ---");
        // Updating account2 details using setters
        account2.setAccountNumber(1002.0);
        account2.setAccountHolder("Helena Mwangi");
        account2.setAccountType("Current");
        
        account2.setAccountHolder(""); 

        System.out.println("\n----INFORMATION ACCESS----");
        System.out.println("Account 2 Holder: " + account2.getAccountHolder());
        System.out.println("Account 2 Type: " + account2.getAccountType());

        System.out.println("\n---VALID TRANSACTIONS ---");
        account1.deposit(500.00);
        account1.withdraw(400.00);
        
        account2.deposit(1000.00);
        account2.withdraw(250.00);

        System.out.println("\n---HANDLING INVALID TRANSACTIONS ---");
        // -ve deposit
        account1.deposit(-700.00);
        
        account1.withdraw(0);
        
        account2.withdraw(5890.00);

        System.out.println("\n---FINAL ACCOUNT DETAILS ---");
        account1.displayAccountDetails();
        account2.displayAccountDetails();
    }
}
