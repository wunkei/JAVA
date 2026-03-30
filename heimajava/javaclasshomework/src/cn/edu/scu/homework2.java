package cn.edu.scu;
import java.util.HashMap;
import java.util.Scanner;

class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

class InvalidAccountException extends Exception {
    public InvalidAccountException(String message) {
        super(message);
    }
}

class Account {
    private String accountNumber;
    private double balance;

    public Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount)  throws InsufficientBalanceException {
        if(amount > balance){
            throw new InsufficientBalanceException("Insufficient balance. Current balance: " + balance);
        }
        balance -= amount;
        //To do error:throws InsufficientBalanceException
    }
}

class BankingSystem {
    private HashMap<String, Account> accounts;

    public BankingSystem() {
        accounts = new HashMap<>();
    }

    public void addAccount(Account account) {
        accounts.put(account.getAccountNumber(), account);
    }
    public void deposit(String accountNumber,double amount){
        Account account = accounts.get(accountNumber);
        if(account == null) {
            System.err.println("Deposit failed: Invalid account number " + accountNumber);
            return;
        }
        account.deposit(amount);
    }
    /*public int ensureaccount (String accountNumber){
        Account account = accounts.get(accountNumber);

        if(account == null) {
            System.err.println("Deposit failed: Invalid account number " + accountNumber);
            return 1;
        }
        return 0;
    }*/
    public void withdraw(String accountNumber,double amount){
        Account account = accounts.get(accountNumber);
        if (account == null) {
            System.err.println("Withdrawal failed: Invalid account number " + accountNumber);
            return;
        }
        try {
            account.withdraw(amount);
        } catch (InsufficientBalanceException e) {
            System.err.println("Withdrawal failed: " + e.getMessage());
        }
    }

    public void makeTransaction(String accountNumber,double amount) {
        Account account = accounts.get(accountNumber);
        if (account == null) {
            System.err.println("Transaction failed: Invalid account number " + accountNumber);
            return;
        }
        try {
            account.withdraw(amount);
            System.out.println("Transaction successful: Withdrawal of " + amount + " from account " + accountNumber);
        } catch (InsufficientBalanceException e) {
            System.err.println("Transaction failed: " + e.getMessage());
        }
    }
}

public class homework2 {
    public static void main(String[] args) {
        // Create a banking system
        BankingSystem bankingSystem = new BankingSystem();

        // Create some accounts
        Account account1 = new Account("12345", 1000.0);
        Account account2 = new Account("67890", 500.0);

        // Add accounts to the banking system
        bankingSystem.addAccount(account1);
        bankingSystem.addAccount(account2);

        // Perform transactions
        bankingSystem.makeTransaction("12345", 200.0); // Valid transaction
        bankingSystem.makeTransaction("67890", 600.0); // Insufficient balance
        bankingSystem.makeTransaction("99999", 100.0); // Invalid account number

        java.util.Scanner sc = new java.util.Scanner(System.in);
        int choice = 0;
        String myAccountNumber;
        do{
            System.out.println("Welcome to banking system");
            System.out.println("enter 1 to deposit money");
            System.out.println("enter 2 to withdraw money");
            System.out.println("enter 3 to transfer");
            System.out.println("enter 4 to exit");
            choice = sc.nextInt();

            if(choice != 4){
                System.out.println("enter your account numbers");
                myAccountNumber = sc.next();
                /*if(bankingSystem.ensureaccount(myAccountNumber) == 1) continue;*/
                switch(choice){
                    case 1:
                        System.out.println("enter your deposit number");
                        double amount = sc.nextDouble();
                        bankingSystem.deposit(myAccountNumber, amount);
                        break;
                    case 2:
                        System.out.println("enter your withdraw number");
                        amount = sc.nextDouble();
                        bankingSystem.withdraw(myAccountNumber, amount);
                        break;
                    case 3:
                        System.out.println("enter your transfer number");
                        amount = sc.nextDouble();
                        bankingSystem.makeTransaction(myAccountNumber, amount);
                        break;
                    default:
                        System.err.println("无效的选择！");

                }
            }

        }
        while(choice != 4);
    }
}
