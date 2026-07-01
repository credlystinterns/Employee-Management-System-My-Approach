package com.myapp;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Delete {

    private Delete() {
    }

    public static void deleteEmployees(Scanner sc,
                                       Map<Integer, Employee> mp,
                                       Map<String, List<Employee>> departmentEmployees) {

        // Deleting the employee
        System.out.println("Please Provide the Employee Id to be Deleted :");
        int delId = sc.nextInt();
        sc.nextLine();

        Employee empToDelete = mp.get(delId);

        if (empToDelete == null) {
            System.out.println("Employee is not found");
        } else {

            departmentEmployees
                    .get(empToDelete.getDepartment().toLowerCase())
                    .remove(empToDelete);

            mp.remove(delId); // remove by ID
            System.out.println("Account Deleted Successfully");
        }
    }
}
