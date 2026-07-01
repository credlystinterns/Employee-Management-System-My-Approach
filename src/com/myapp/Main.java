package com.myapp;

import java.util.*;

public class Main {
    enum Operations {
        CREATE(1),
        READ(2),
        UPDATE(3),
        DELETE(4),
        DISPLAY(5),
        EXIT(6);

        private int selection;

        Operations(int selection) {
            this.selection = selection;
        }

        public static Operations select(int selection) {
            return switch (selection) {
                case 1 -> CREATE;
                case 2 -> READ;
                case 3 -> UPDATE;
                case 4 -> DELETE;
                case 5 -> DISPLAY;
                case 6 -> EXIT;
                default -> null;
            };
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Map<Integer, Employee> mp = new HashMap<>();
        Map<String, List<Employee>> departmentEmployees = new HashMap<>();

        while (true) {

            System.out.println("""
                    Choose Operation:
                    1. Create
                    2. Read
                    3. Update
                    4. Delete
                    5. Display
                    6. Exit
                    """);

            int op = sc.nextInt();
            sc.nextLine();

            Operations operation = Operations.select(op);

            if (operation == null) {
                System.out.println("Invalid Operation!");
            } else {
                switch (operation) {
                    case CREATE:
                        Create.createEmployees(sc, mp, departmentEmployees);
                        break;
                    case READ:
                        Read.readEmployees(sc, mp, departmentEmployees);
                        break;
                    case UPDATE:
                        Update.updateEmployees(sc, mp, departmentEmployees);
                        break;
                    case DELETE:
                        Delete.deleteEmployees(sc, mp, departmentEmployees);
                        break;
                    case DISPLAY:
                        Display.displayDetails(mp, departmentEmployees);
                        break;
                    case EXIT:
                        System.out.println("Exiting the Application");
                        return;
                }
            }
        }
    }
}
