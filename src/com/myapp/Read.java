package com.myapp;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Read {

    enum Parameters {
        ID(1),
        NAME(2),
        DEPARTMENT(3);

        private int param;

        Parameters(int param) {
            this.param = param;
        }

        public static Parameters choiceParam(int param) {
            return switch (param) {
                case 1 -> Parameters.ID;
                case 2 -> Parameters.NAME;
                case 3 -> Parameters.DEPARTMENT;
                default -> null;
            };
        }
    }

    private Read() {
    }

    public static void readEmployees(Scanner sc,
                                     Map<Integer, Employee> mp,
                                     Map<String, List<Employee>> departmentEmployees) {

        System.out.println("""
                What is the Parameter You Want:
                1. ID
                2. NAME
                3. DEPARTMENT
                """);

        int param = sc.nextInt();
        sc.nextLine();
        Parameters parameter = Parameters.choiceParam(param);

        if (parameter == null) {
            System.out.println("Invalid Selection");
            return;
        }

        switch (parameter) {

            // By ID
            case ID:
                System.out.println("Fetching by the employee id , Please enter the employee id: ");
                int employeeId = sc.nextInt();
                sc.nextLine();

                Employee empById = mp.get(employeeId);
                if (empById != null) {
                    empById.addActivity("Your Details are fetched");
                    System.out.println(empById);
                } else {
                    System.out.println("ID is Invalid");
                }
                break;

            case NAME:

                // By the Name
                System.out.println("Fetching by the employee name , Please enter the employee name: ");
                String employeeName = sc.nextLine().toLowerCase();
                 if(employeeName.isEmpty()) {
                     System.out.println("Name is Invalid");
                 }

                while (true) {

                    Employee exactMatch = null;
                    for (Employee emp : mp.values()) {
                        if (emp.getName().equals(employeeName)) {
                            exactMatch = emp;
                            break;
                        }
                    }

                    // Exact match case
                    if (exactMatch != null) {
                        exactMatch.addActivity("Your Details are fetched");
                        System.out.println(exactMatch);
                        break;
                    }

                    // Partial match case
                    List<String> partialNames = new ArrayList<>();

                    for (Employee emp : mp.values()) {
                        if (emp.getName().contains(employeeName)) {
                            partialNames.add(emp.getName());
                        }
                    }

                    if (partialNames.isEmpty()) {
                        System.out.println("Employee Name is Invalid");
                        employeeName = sc.nextLine().toLowerCase();
                        continue;
                    }

                    System.out.println("Did you mean:");
                    for (String name : partialNames) {
                        System.out.print(name + " ");
                    }
                    System.out.println();

                    System.out.println("Try Again By Looking through the Suggestions");
                    String lastChance = sc.nextLine().toLowerCase();

                    if (partialNames.contains(lastChance)) {
                        for (Employee emp : mp.values()) {
                            if (emp.getName().equals(lastChance)) {
                                emp.addActivity("Your Details are fetched");
                                System.out.println(emp);
                                break;
                            }
                        }
                        break;
                    } else {
//                        System.out.println("Try Again");
                    }
                }
                break;

            case DEPARTMENT:
                // By the department
                System.out.println("Fetching by the employee dept , Please Enter the Department Name: ");
                String dept = sc.nextLine().toLowerCase();

                List<Employee> empDept = departmentEmployees.get(dept);

                if (empDept == null || empDept.isEmpty()) {
                    System.out.println("Department Name is Invalid");
                } else {
                    System.out.println("The employee details as per the department:");
                    for (Employee emp : empDept) {
                        System.out.println(emp);
                    }
                }
                break;

        }
    }
}
