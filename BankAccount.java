class BankAccount {
    
    String accountNumber;
    String accountHolder;
    double balance;

    
    BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    
    void displayBalance() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Current Balance: " + balance);
        System.out.println(" ");
    }
}

public class Main {
    public static void main(String[] args) {
        
        BankAccount account1 = new BankAccount("1234567890", "Subra", 150000.0);

        
        account1.displayBalance();
    }
}

