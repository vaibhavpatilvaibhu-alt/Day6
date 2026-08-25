package Day6;
import java.util.ArrayList;
import java.util.Scanner;

class Employee {
    String name;
    int age;
    String designation;
    double salary;

    Employee(String name, int age, String designation) {
        this.name = name;
        this.age = age;
        this.designation = designation;

        if (designation.equalsIgnoreCase("Manager")) {
            salary = 25000;
        } else if (designation.equalsIgnoreCase("Programmer")) {
            salary = 20000;
        } else if (designation.equalsIgnoreCase("Tester")) {
            salary = 15000;
        }
    }
}

public class EmployeeManagement {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Employee> employees = new ArrayList<>();

    static void create() {
        String name;
        int age;
        String designation;

        while (true) {
            System.out.print("Enter employee name: ");
            name = sc.nextLine().trim();

            if (name.isEmpty()) {
                System.out.println("Name cannot be empty!");
                continue;
            }

            int spaces = 0;
            boolean validName = true;

            for (int i = 0; i < name.length(); i++) {
                char ch = name.charAt(i);

                if (!Character.isLetter(ch) && ch != ' ') {
                    validName = false;
                    break;
                }

                if (ch == ' ') {
                    spaces++;
                }
            }

            if (!validName) {
                System.out.println("Name should contain only letters and spaces!");
            } else if (spaces > 2) {
                System.out.println("Maximum 2 spaces allowed!");
            } else {
                break;
            }
        }

        while (true) {
            System.out.print("Enter employee age: ");

            if (sc.hasNextInt()) {
                age = sc.nextInt();
                sc.nextLine();

                if (age >= 16 && age <= 66) {
                    break;
                } else {
                    System.out.println("Age must be between 16 and 66!");
                }
            } else {
                System.out.println("Please enter a valid number!");
                sc.nextLine();
            }
        }

        while (true) {
            System.out.print("Enter designation (Manager/Programmer/Tester): ");
            designation = sc.nextLine().trim();

            if (designation.equalsIgnoreCase("Manager") ||
                designation.equalsIgnoreCase("Programmer") ||
                designation.equalsIgnoreCase("Tester")) {
                break;
            } else {
                System.out.println("Invalid designation!");
                System.out.println("Only Manager, Programmer or Tester allowed.");
            }
        }

        Employee e = new Employee(name, age, designation);

        System.out.println("\n--- Employee Details ---");
        System.out.println("Name: " + e.name);
        System.out.println("Age: " + e.age);
        System.out.println("Designation: " + e.designation);
        System.out.println("Default Salary: ₹" + e.salary);

        System.out.print("Save employee? (yes/no): ");
        String answer = sc.nextLine().trim();

        if (answer.equalsIgnoreCase("yes")) {
            employees.add(e);
            System.out.println("Employee saved successfully!");
        } else {
            System.out.println("Employee was not saved.");
        }
    }

    static void display() {
        if (employees.isEmpty()) {
            System.out.println("No employee records available.");
            return;
        }

        System.out.println("\n===== Employee Details =====");

        for (Employee e : employees) {
            System.out.println("-------------------------");
            System.out.println("Name: " + e.name);
            System.out.println("Age: " + e.age);
            System.out.println("Designation: " + e.designation);
            System.out.println("Salary: ₹" + e.salary);
        }
    }

    static void raiseSalary() {
        if (employees.isEmpty()) {
            System.out.println("No employee records available.");
            return;
        }

        System.out.print("Enter employee name to raise salary: ");
        String searchName = sc.nextLine().trim();
        Employee foundEmployee = null;

        for (Employee e : employees) {
            if (e.name.equalsIgnoreCase(searchName)) {
                foundEmployee = e;
                break;
            }
        }

        if (foundEmployee == null) {
            System.out.println("Employee with name '" + searchName + "' not found!");
            return;
        } 

        double percentage;

        while (true) {
            System.out.print("Enter salary raise percentage (1-10)%: ");

            if (sc.hasNextDouble()) {
                percentage = sc.nextDouble();
                sc.nextLine();

                if (percentage >= 1 && percentage <= 10) {
                    break;
                } else {
                    System.out.println("Salary raise must be between 1% and 10%!");
                }
            } else {
                System.out.println("Please enter a valid percentage!");
                sc.nextLine();
            }
        }

        double oldSalary = foundEmployee.salary;
        double raiseAmount = oldSalary * percentage / 100;
        foundEmployee.salary = oldSalary + raiseAmount;

        System.out.println("\n===== Salary Updated =====");
        System.out.println("Employee Name: " + foundEmployee.name);
        System.out.println("Designation: " + foundEmployee.designation);
        System.out.println("Previous Salary: ₹" + oldSalary);
        System.out.println("Raise Percentage: " + percentage + "%");
        System.out.println("Raise Amount: ₹" + raiseAmount);
        System.out.println("Updated Salary: ₹" + foundEmployee.salary);
    }

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== Employee Management =====");
            System.out.println("1. Create Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Raise Salary");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            if (sc.hasNextInt()) {
                choice = sc.nextInt();
                sc.nextLine();
            } else {
                System.out.println("Invalid choice! Please enter a number.");
                sc.nextLine();
                choice = 0;
                continue;
            }

            switch (choice) {
                case 1:
                    create();
                    break;
                case 2:
                    display();
                    break;
                case 3:
                    raiseSalary();
                    break;
                case 4:
                    System.out.println("Thank you for using Employee Management System!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 4);

        sc.close();
    }
}