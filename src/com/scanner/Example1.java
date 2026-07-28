package com.scanner;
import java.util.Scanner;
public class Example1 {
	public void getData(String name,int id,long phonenumber,String street,int pincode) {
		System.out.println(name);
		System.out.println(id);
		System.out.println(phonenumber);
		System.out.println(street);
		System.out.println(pincode);
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Name : ");
		String name=sc.nextLine();
		System.out.println("Enter ID : ");
		int id=sc.nextInt();
		System.out.println("Enter Phone Number:");
		long phonenumber=sc.nextLong();
		sc.nextLine();
		System.out.println("Enter street : ");
		String street=sc.nextLine();
		
		System.out.println("Enter pincode : ");
		int pincode=sc.nextInt();
		
		new Example1().getData(name,id,phonenumber,street,pincode) ;
			sc.close();
		
		

	}

}
