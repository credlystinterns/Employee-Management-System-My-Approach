package com.myapp;

import java.util.List;
import java.util.Map;

public class Display {
    private Display(){

    }
    public static void displayDetails(Map<Integer,Employee> mp,Map<String,List<Employee>> departmentEmployees){
        // Printing the Final Values of the Map
        System.out.println("Final Details:");
        for (Employee emp : mp.values()) {
            System.out.println(emp);
        }

        // Printing the Final Details As per Department Wise
        System.out.println("Department Wise:");
        for (Map.Entry<String, List<Employee>> entry : departmentEmployees.entrySet()) {
            System.out.println("Department :" + entry.getKey());
            for (Employee emp : departmentEmployees.get(entry.getKey())) {
                System.out.println(emp);
            }
        }
    }
}
