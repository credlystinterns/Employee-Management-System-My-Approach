package com.myapp;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Update {

    private Update() {

    }

    enum UpdateType {
        DEPARTMENT(1),
        SALARY(2);

        private int type;

        UpdateType(int type) {
            this.type = type;
        }

        public static UpdateType choiceType(int type) {
            return switch (type) {
                case 1 -> DEPARTMENT;
                case 2 -> SALARY;
                default -> null;
            };
        }
    }

    public static void updateEmployees(Scanner sc,
                                       Map<Integer, Employee> mp,
                                       Map<String, List<Employee>> departmentEmployees) {

        Employee target = null;
        String empName;

        System.out.println("Provide the Employee Name: ");
        empName = sc.nextLine().toLowerCase();

        while (true) {

            for (Employee emp : mp.values()) {
                if (emp.getName().equals(empName)) {
                    target = emp;
                    break;
                }
            }

            if (target != null) {
                break;
            }

            List<String> partialNames = new ArrayList<>();
            for (Employee emp : mp.values()) {
                if (emp.getName().contains(empName)) {
                    partialNames.add(emp.getName());
                }
            }

            if (partialNames.isEmpty()) {
                System.out.println("Employee Name is Invalid. Try Again:");
                empName = sc.nextLine().toLowerCase();
                continue;
            }

            System.out.println("Did you mean:");
            for (String name : partialNames) {
                System.out.print(name + " ");
            }
            System.out.println();

            System.out.println("Try Again By Looking through the Suggestions");
            empName = sc.nextLine().toLowerCase();
        }

        System.out.println("""
                Choose Update Type:
                1. Updating Department
                2. Updating Salary
                """);

        int updateChoice = sc.nextInt();
        sc.nextLine();
        UpdateType updateType = UpdateType.choiceType(updateChoice);

        if (updateType == null) {
            System.out.println("Invalid Update Type");
            return;
        }

        switch (updateType) {

            case DEPARTMENT:
                String oldDept = target.getDepartment().toLowerCase();

                System.out.println("Provide the new Department Name: ");
                String newDepartment = sc.nextLine().trim();

                if (newDepartment.isEmpty()) {
                    System.out.println("Department Name is Invalid. Update cancelled.");
                } else {
                    target.setDepartment(newDepartment);
                    target.addActivity("Department is Updated to : " + newDepartment);

                    departmentEmployees.get(oldDept).remove(target);
                    departmentEmployees
                            .computeIfAbsent(newDepartment.toLowerCase(), k -> new ArrayList<>())
                            .add(target);

                    System.out.println(target);
                }
                break;

            case SALARY:
                System.out.println("Provide the new Salary: ");
                Integer newSalary = sc.nextInt();
                sc.nextLine();

                if (newSalary != null && newSalary > 0) {
                    target.setSalary(newSalary);
                    target.addActivity("Salary is Updated to : " + newSalary);
                    System.out.println(target);
                } else {
                    System.out.println("Invalid Salary. Update cancelled.");
                }
                break;
        }
    }
}
