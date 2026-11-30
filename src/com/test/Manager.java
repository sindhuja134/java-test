
package com.test;
class Manager extends Employee {

    Manager(int id, String name, double salary) {
        super(id, name, salary);
    }

    @Override
    double calculateSalary() {
        return basicSalary + (basicSalary * 0.30)
                + (basicSalary * 0.20);
    }
}