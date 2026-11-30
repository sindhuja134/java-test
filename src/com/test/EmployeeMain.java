
package com.test;
public class EmployeeMain {
    public static void main(String[] args) {

        Developer d = new Developer(101, "Sindhuja", 30000);
        Manager m = new Manager(102, "Ravi", 50000);

        System.out.println("Developer Details");
        d.display();

        System.out.println("\nManager Details");
        m.display();
    }
}