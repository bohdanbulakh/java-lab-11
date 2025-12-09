package org.example;

import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        DatabaseService dbService = new DatabaseService();
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
        int choice = -1;

        while (choice != 0) {
            System.out.println("\n--- Database Lab Menu ---");
            System.out.println("1. Show all employees");
            System.out.println("2. Show all tasks");
            System.out.println("3. Show employees by department");
            System.out.println("4. Add task to employee");
            System.out.println("5. Show tasks for employee");
            System.out.println("6. Delete employee");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine();
            } else {
                scanner.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    dbService.getAllEmployees();
                    break;
                case 2:
                    dbService.getAllTasks();
                    break;
                case 3:
                    System.out.print("Enter department name (e.g. IT Department): ");
                    String dept = scanner.nextLine();
                    dbService.getEmployeesByDepartment(dept);
                    break;
                case 4:
                    System.out.print("Enter task description: ");
                    String desc = scanner.nextLine();
                    System.out.print("Enter employee ID: ");
                    int empId = scanner.nextInt();
                    dbService.addTask(desc, empId);
                    break;
                case 5:
                    System.out.print("Enter employee ID: ");
                    int idForTasks = scanner.nextInt();
                    dbService.getTasksByEmployee(idForTasks);
                    break;
                case 6:
                    System.out.print("Enter employee ID to delete: ");
                    int delId = scanner.nextInt();
                    dbService.deleteEmployee(delId);
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
        scanner.close();
    }
}