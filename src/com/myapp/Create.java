package com.myapp;

import java.util.*;
import java.util.Random;

public class Create {

    private Create() {
    }

    public static void createEmployees(Scanner sc,
                                       Map<Integer, Employee> mp,
                                       Map<String, List<Employee>> departmentEmployees) {

        Integer id = null;
        Integer salary = null;

        // Name Input & Verification
        System.out.println("Please enter your name:");
        String name = sc.nextLine().toLowerCase();

        while (name.isEmpty()) {
            System.out.println("Employee name is invalid. Please Enter again:");
            name = sc.nextLine().toLowerCase();
        }

        // Name uniqueness check
        for (Employee emp : mp.values()) {
            if (emp.getName().equals(name)) {
                System.out.println("Employee with this name already exists");
                return;
            }
        }

        // Email Input & Verification
        System.out.println("Please enter your email:");
        String email;
        do {
            email = sc.nextLine();
            if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
                System.out.println("Email is invalid. Please Enter again:");
            }
        } while (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"));

        // Department Input & Verification
        System.out.println("Please enter your department:");
        String department;
        do {
            department = sc.nextLine();
            if (department.isEmpty()) {
                System.out.println("Department is invalid. Please Enter again:");
            }
        } while (department.isEmpty());

        // Salary Input & Verification
        System.out.println("Please enter your salary:");
        do {
            while (!sc.hasNextInt()) {
                System.out.println("Salary must be an Integer. Please Enter again:");
                sc.next();
            }
            salary = sc.nextInt();
            if (salary <= 0) {
                System.out.println("Salary must be greater than zero. Please Enter again:");
            }
            sc.nextLine();
        } while (salary <= 0);

        // Assignment of a Random Unique ID
        Random random = new Random();
        id = random.nextInt(10000);

        while (id <= 0 || mp.containsKey(id)) {  // id uniqueness check
            System.out.println("Invalid ID Try Again");
            id = random.nextInt(10000);
        }

        System.out.println("ID allocated to the Employee: " + id);

        Employee emp = new Employee(id, name, email, department, salary, new ArrayList<>());
        emp.addActivity("Congratulations! Your Employee Account is activated");

        mp.put(id, emp); // id as key

        departmentEmployees
                .computeIfAbsent(department.toLowerCase(), k -> new ArrayList<>())
                .add(emp);

        System.out.println(emp);
    }
}
