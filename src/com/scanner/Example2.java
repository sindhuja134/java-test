package com.scanner;
import java.util.Scanner;
public class Example2 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter gender: ");
		String gender=sc.next();
		System.out.println("Enter age: ");
		int age=sc.nextInt();
		if(age>=23 && gender.equals("female")||(age>=27&& gender.equals("male"))) {
			System.out.println("Eligible for voting");
		}else {
			System.out.println("Not eligible for voting");
		}
		

	}

}
