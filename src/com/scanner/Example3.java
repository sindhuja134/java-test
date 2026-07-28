package com.scanner;
import java.util.Scanner;
public class Example3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int attempts=0;
		do {
		System.out.println("Enter user name:");
		String name=sc.nextLine();
		System.out.println("Enter Password:");
		String password=sc.nextLine();
		
		if(name.equals("admin@123")&& password.equals("admin123")){
		System.out.println("Login Successfully");
		break;

	}else {
		attempts++;
		System.out.println("You have a:"+(3-attempts)+"left");
	}
		}while(attempts<3) ;
			System.out.println("Try after 24 hours");
			
			sc.close();
		}}
	
	