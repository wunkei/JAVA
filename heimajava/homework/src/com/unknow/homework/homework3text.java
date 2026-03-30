package com.unknow.homework;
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
        System.out.println("Deposit successful! New balance for account " + accountNumber + ": " + balance);
    }

    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance. Current balance: " + balance);
        }
        balance -= amount;
        System.out.println("Withdrawal successful! New balance for account " + accountNumber + ": " + balance);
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

    public void deposit(String accountNumber, double amount) {
        Account account = accounts.get(accountNumber);
        if(account == null) {
            System.out.println("Deposit failed: Invalid account number " + accountNumber);
            return;
        }
        account.deposit(amount);
    }

    public void withdraw(String accountNumber, double amount) {
        Account account = accounts.get(accountNumber);
        if (account == null) {
            System.out.println("Withdrawal failed: Invalid account number " + accountNumber);
            return;
        }
        try {
            account.withdraw(amount);
        } catch (InsufficientBalanceException e) {
            System.out.println("Withdrawal failed: " + e.getMessage());
        }
    }

    public void makeTransaction(String accountNumber, double amount) {
        Account account = accounts.get(accountNumber);
        if (account == null) {
            System.out.println("Transaction failed: Invalid account number " + accountNumber);
            return;
        }
        try {
            account.withdraw(amount);
            System.out.println("Transaction successful: Withdrawal of " + amount + " from account " + accountNumber);
        } catch (InsufficientBalanceException e) {
            System.out.println("Transaction failed: " + e.getMessage());
        }
    }
}

public class homework3text {
    public static void main(String[] args) {
        BankingSystem bankingSystem = new BankingSystem();
        Account account1 = new Account("12345", 1000.0);
        Account account2 = new Account("67890", 500.0);
        bankingSystem.addAccount(account1);
        bankingSystem.addAccount(account2);
        bankingSystem.makeTransaction("12345", 200.0);
        bankingSystem.makeTransaction("67890", 600.0);
        bankingSystem.makeTransaction("99999", 100.0);

        Scanner sc = new Scanner(System.in);
        int choice;
        String myAccountNumber;
        do {
            System.out.println("\n欢迎来到银行系统");
            System.out.println("1. 存款");
            System.out.println("2. 取款");
            System.out.println("3. 交易");
            System.out.println("4. 退出");
            System.out.print("请输入选择：");
            choice = sc.nextInt();

            if(choice != 4) {
                System.out.print("请输入您的账号：");
                myAccountNumber = sc.next();
                double amount;
                switch(choice) {
                    case 1:
                        System.out.print("请输入存款金额：");
                        amount = sc.nextDouble();
                        bankingSystem.deposit(myAccountNumber, amount);
                        break;
                    case 2:
                        System.out.print("请输入取款金额：");
                        amount = sc.nextDouble();
                        bankingSystem.withdraw(myAccountNumber, amount);
                        break;
                    case 3:
                        System.out.print("请输入交易金额：");
                        amount = sc.nextDouble();
                        bankingSystem.makeTransaction(myAccountNumber, amount);
                        break;
                    default:
                        System.out.println("无效的选择！");
                }
            }
        } while(choice != 4);
        sc.close();
    }
}
