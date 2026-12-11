package banking;

public class BankAccount {
    private double accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;

    public BankAccount() {
        this.accountNumber = 10000.0;
        this.accountHolder = "Unknown";
        this.accountType = "Savings";
        this.balance = 0.0;
    }

    public BankAccount(double accountNumber, String accountHolder, String accountType, double initialBalance){
        setAccountNumber(accountNumber);
        setAccountHolder(accountHolder);
        setAccountType(accountType);
        
       //Bal >=0
        if (initialBalance >= 0) {
            this.balance = initialBalance;
        } 
        else {
            System.out.println("Error: Initial balance cannot be negative.");
            this.balance = 0.0;
        }
    }

    public double getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    public void setAccountNumber(double accountNumber) {
        //Account number cannot be empty
        if (accountNumber >0) {
            this.accountNumber = accountNumber;
        } 
        else {
            System.out.println("Error: Account number cannot be empty.");
        }
    }

    public void setAccountHolder(String accountHolder) {
        // Business Rule: Account holder cannot be empty
        if (accountHolder != null && !accountHolder.trim().isEmpty()) {
            this.accountHolder = accountHolder;
        } 
        else {
            System.out.println("Error: Account holder name cannot be empty.");
        }
    }

    public void setAccountType(String accountType) {
        if (accountType != null && (accountType.equalsIgnoreCase("Savings") || accountType.equalsIgnoreCase("Current"))) {
            this.accountType = accountType;
        } 
        else {
            System.out.println("Error: Account type must be 'Savings' or 'Current'. Defaulting to 'Savings'.");
            this.accountType = "Savings";
        }
    }

    //Deposit method
    public void deposit(double amount) {
        // Deposits must be positive
        if (amount > 0) {
            balance += amount;
            System.out.println("Successfully deposited $" + amount + " into account " + accountNumber);
        } 
        else {
            System.out.println("Invalid deposit: Amount must be positive.");
        }
    }

    //Withdraw method
    public void withdraw(double amount) {
    //Withdrawals must be positive & cannot exceed available balance
        if (amount <= 0) {
            System.out.println("Invalid withdrawal: Amount must be positive.");
        } else if (amount > balance) {
            System.out.println("Invalid withdrawal: Insufficient funds available. Balance is $" + balance);
        } 
        else {
            balance -= amount;
            System.out.println("Successfully withdrew $" + amount + " from account " + accountNumber);
        }
    }

    //Display account details method
    public void displayAccountDetails() {
        System.out.println("---------------------------------");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Account Type   : " + accountType);
        System.out.println("Balance        : $" + String.format("%.2f", balance));
        System.out.println("---------------------------------");
}

}
