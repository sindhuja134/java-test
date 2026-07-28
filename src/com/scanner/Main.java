package com.scanner;
import java.util.Scanner;
public class Main {
 public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your name: ");
		String name=sc.nextLine();
		System.out.println("Enter your address: ");
		String address =sc.nextLine();
		System.out.println("Enter your phone  number: ");
		long phone=sc.nextLong();
		System.out.println("Enter your intial deposit balance: ");
		double balance=sc.nextDouble();
		BankApplication account=new BankApplication(name,address,phone ,balance);
		int option;  
		do {
			System.out.println("\n**** Select an option from below ****");
			System.out.println("1. Withdraw");
			System.out.println("2. Deposit");
			System.out.println("3. Show Balance");
			System.out.println("4. Exit");
			System.out.println("Enter your option:");
			option=sc.nextInt();
			switch(option) {
					case 1:
						System.out.println("Enter your withdrawal amount: ");
						double withdrawAmount=sc.nextDouble();
						account.withdraw(withdrawAmount);
						break;
					case 2:
						System.out.print("Enter deposit money: ");
	                    double depositAmount = sc.nextDouble();
	                    account.deposit(depositAmount);
	                    break;
	                case 3:
	                    account.showBalance();break;
	                case 4:
	                    System.out.println("Thank You!"); break;
                    default:
	                    System.out.println("Invalid option");}}
		      while (option != 4);
		sc.close();}}

	


