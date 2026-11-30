package com.test;

import java.util.ArrayList;

public class StudentDetails {
    public static void main(String[] args) {

        ArrayList<Student> list = new ArrayList<>();

        list.add(new Student(101, "Sindhuja", 85));
        list.add(new Student(102, "Teju", 72));
        list.add(new Student(103, "Priya", 90));
        list.add(new Student(104, "Shiva", 65));

        
        System.out.println("All Students:");
        for (Student s : list) {
            s.display();
        }

        
        Student highest = list.get(0);

        for (Student s : list) {
            if (s.marks > highest.marks) {
                highest = s;
            }
        }

        System.out.println("\nHighest Marks:");
        highest.display();

       
        System.out.println("\nStudents Above 75 Marks:");

        for (Student s : list) {
            if (s.marks > 75) {
                s.display();
            }
        }

      
        int searchId = 102;
        boolean found = false;

        for (Student s : list) {
            if (s.studentId == searchId) {
                System.out.println("\nStudent Found:");
                s.display();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student Not Found");
        }
    }
}