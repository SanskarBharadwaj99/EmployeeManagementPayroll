
import java.util.Scanner;

public class EmployeeManagementApp {

    // Fixed-size array
    private static Employee[] employees = new Employee[100];

    // Employee counter
    private static int employeeCount = 0;

    // Scanner object
    private static Scanner scanner = new Scanner(System.in);

    // Main method
    public static void main(String[] args) {

        int choice;

        do {

            displayMenu();

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    addFullTimeEmployee();
                    break;

                case 2:
                    addContractEmployee();
                    break;

                case 3:
                    viewAllEmployees();
                    break;

                case 4:
                    searchEmployee();
                    break;

                case 5:
                    calculateEmployeePay();
                    break;

                case 6:
                    displayEmployeeCount();
                    break;

                case 7:
                    System.out.println(
                            "Thank you for using Employee Management System!");
                    break;

                default:
                    System.out.println(
                            "Invalid choice! Please select between 1 and 7.");
            }

        } while (choice != 7);

        scanner.close();
    }

    // Display menu
    private static void displayMenu() {

        System.out.println("\n========== EMPLOYEE MANAGEMENT SYSTEM ==========");
        System.out.println("1. Add Full-Time Employee");
        System.out.println("2. Add Contract Employee");
        System.out.println("3. View All Employees");
        System.out.println("4. Search Employee by ID");
        System.out.println("5. Calculate Employee Monthly Pay");
        System.out.println("6. Display Total Employee Count");
        System.out.println("7. Exit");
    }

    // Add Full-Time Employee
    private static void addFullTimeEmployee() {

        if (employeeCount == employees.length) {
            System.out.println("Employee capacity is full!");
            return;
        }

        System.out.println("\n--- Add Full-Time Employee ---");

        int id = readPositiveInt("Enter Employee ID: ");

        if (isDuplicateId(id)) {
            System.out.println("Employee ID already exists!");
            return;
        }

        String name = readNonBlankString("Enter Employee Name: ");

        String department =
                readNonBlankString("Enter Department: ");

        double basicSalary =
                readNonNegativeDouble("Enter Basic Salary: ");

        double hraPercentage;

        do {

            hraPercentage = readDouble("Enter HRA Percentage: ");

            if (hraPercentage < 0 || hraPercentage > 100) {
                System.out.println(
                        "HRA must be between 0 and 100.");
            }

        } while (hraPercentage < 0 || hraPercentage > 100);

        double otherAllowance =
                readNonNegativeDouble("Enter Other Allowance: ");

        try {

            FullTimeEmployee employee =
                    new FullTimeEmployee(
                            id,
                            name,
                            department,
                            basicSalary,
                            hraPercentage,
                            otherAllowance
                    );

            employees[employeeCount] = employee;
            employeeCount++;

            System.out.println(
                    "Full-Time Employee added successfully!");

        } catch (IllegalArgumentException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // Add Contract Employee
    private static void addContractEmployee() {

        if (employeeCount == employees.length) {
            System.out.println("Employee capacity is full!");
            return;
        }

        System.out.println("\n--- Add Contract Employee ---");

        int id = readPositiveInt("Enter Employee ID: ");

        if (isDuplicateId(id)) {
            System.out.println("Employee ID already exists!");
            return;
        }

        String name = readNonBlankString("Enter Employee Name: ");

        String department =
                readNonBlankString("Enter Department: ");

        double dailyRate =
                readNonNegativeDouble("Enter Daily Rate: ");

        int payableDays;

        do {

            payableDays = readInt(
                    "Enter Payable Days (0-31): ");

            if (payableDays < 0 || payableDays > 31) {
                System.out.println(
                        "Payable days must be between 0 and 31.");
            }

        } while (payableDays < 0 || payableDays > 31);

        try {

            ContractEmployee employee =
                    new ContractEmployee(
                            id,
                            name,
                            department,
                            dailyRate,
                            payableDays
                    );

            employees[employeeCount] = employee;
            employeeCount++;

            System.out.println(
                    "Contract Employee added successfully!");

        } catch (IllegalArgumentException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // Check duplicate employee ID
    private static boolean isDuplicateId(int id) {

        for (int i = 0; i < employeeCount; i++) {

            if (employees[i].getEmployeeId() == id) {
                return true;
            }
        }

        return false;
    }

    // View all employees
    private static void viewAllEmployees() {

        if (employeeCount == 0) {
            System.out.println("No employees found!");
            return;
        }

        System.out.println("\n========== ALL EMPLOYEES ==========");

        for (int i = 0; i < employeeCount; i++) {

            System.out.println("\nEmployee " + (i + 1));

            employees[i].displayEmployeeDetails();

            System.out.println("-----------------------------------");
        }
    }

    // Find employee index using ID
    private static int findEmployeeIndex(int id) {

        for (int i = 0; i < employeeCount; i++) {

            if (employees[i].getEmployeeId() == id) {
                return i;
            }
        }

        return -1;
    }

    // Search employee
    private static void searchEmployee() {

        if (employeeCount == 0) {
            System.out.println("No employees registered yet!");
            return;
        }

        int id = readPositiveInt(
                "Enter Employee ID to search: ");

        int index = findEmployeeIndex(id);

        if (index == -1) {

            System.out.println("Employee not found!");

        } else {

            System.out.println("\nEmployee found!");

            employees[index].displayEmployeeDetails();
        }
    }

    // Calculate employee monthly pay
    private static void calculateEmployeePay() {

        if (employeeCount == 0) {
            System.out.println("No employees registered yet!");
            return;
        }

        int id = readPositiveInt("Enter Employee ID: ");

        int index = findEmployeeIndex(id);

        if (index == -1) {

            System.out.println("Employee not found!");

        } else {

            Employee employee = employees[index];

            System.out.println("\nEmployee Name: "
                    + employee.getEmployeeName());

            System.out.println("Monthly Pay: "
                    + employee.calculateMonthlyPay());
        }
    }

    // Display employee count
    private static void displayEmployeeCount() {

        System.out.println(
                "Total Employees: " + employeeCount);
    }

    // Read integer input
    private static int readInt(String message) {

        while (true) {

            System.out.print(message);

            try {

                return Integer.parseInt(
                        scanner.nextLine().trim());

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter a valid integer!");
            }
        }
    }

    // Read positive integer
    private static int readPositiveInt(String message) {

        while (true) {

            int value = readInt(message);

            if (value > 0) {
                return value;
            }

            System.out.println(
                    "Employee ID must be positive!");
        }
    }

    // Read double input
    private static double readDouble(String message) {

        while (true) {

            System.out.print(message);

            try {

                double value = Double.parseDouble(
                        scanner.nextLine().trim());

                if (Double.isNaN(value)
                        || Double.isInfinite(value)) {

                    System.out.println(
                            "Please enter a finite number!");

                    continue;
                }

                return value;

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter a valid number!");
            }
        }
    }

    // Read non-negative double
    private static double readNonNegativeDouble(String message) {

        while (true) {

            double value = readDouble(message);

            if (value >= 0) {
                return value;
            }

            System.out.println(
                    "Value cannot be negative!");
        }
    }

    // Read non-blank string
    private static String readNonBlankString(String message) {

        while (true) {

            System.out.print(message);

            String value = scanner.nextLine().trim();

            if (!value.isBlank()) {
                return value;
            }

            System.out.println(
                    "This field cannot be blank!");
        }
    }
}

