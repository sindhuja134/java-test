 package com.scanner;

public class BankApplication {
String customerName;
String customerAddress;
long phoneNumber;
double balance;

public BankApplication(String customerName,String customerAddress,long phoneNumber,double balance) {
	
this.customerName=customerName;
this.customerAddress =customerAddress;
this.phoneNumber=phoneNumber;
this.balance=balance;

System.out.println("Accoutn Created Successfully");
}

public void deposit(double amount) {
	if(amount<=0) {
		System.out.println("Invalid deposit amount");
		}else {
			balance=balance+amount;
			System.out.println("Deposit Successfully, avialble balance :" + balance);
			
		}
}

public void withdraw(double amount) {
	if(amount<=0) {
		System.out.println("Invalid withdrawal amount");
		
	}else if(amount<=balance) {
		balance-=amount;
		System.out.println("Wthdrawal Successful");
		System.out.println("Insufficient funds:");
	}else {
		System.out.println("Insufficient funds");
	}
		}


public void showBalance() {
	System.out.println(" Your Balnce is : " + balance);
}
}
