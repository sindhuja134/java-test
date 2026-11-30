
package com.test;

public class BankAccount {

    private int accNum;
    private String accHolderName;
    private double balance;

    public BankAccount(int accNum, String accHolderName, double balance) {
        this.accNum = accNum;
        this.accHolderName = accHolderName;
        this.balance = balance;
    }

   
    public int getAccNum() {
        return accNum;
    }

    public String getAccHolderName() {
        return accHolderName;
    }

    public double getBalance() {
        return balance;
    }

    
    public void deposit(double amount) {
        try {
            if (amount <= 0) {
                throw new Exception("Invalid Amount");
            }

            balance = balance + amount;
            System.out.println("Deposit Successfully");
            System.out.println("Updated Balance: " + balance);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

  
    public void withdraw(double amount) {
        try {
            if (amount <= 0) {
                throw new Exception("Invalid Amount");
            }

            if (balance < amount) {
                throw new Exception("Insufficient Balance");
            }

            balance = balance - amount;
            System.out.println("Withdraw Successfully");
            System.out.println("Updated Balance: " + balance);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

   
    public void display() {
        System.out.println("Account Number: " + accNum);
        System.out.println("Account Holder: " + accHolderName);
        System.out.println("Final Balance: " + balance);
    }

    public static void main(String[] args) {

        BankAccount b = new BankAccount(101, "Sindhuja", 10000);

        b.deposit(5000);
        b.withdraw(3000);

        b.display();
    }
}
