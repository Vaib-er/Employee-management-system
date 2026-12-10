import java.util.List;
import java.util.Scanner;

public class Main {
    private static final EmployeeService service = new EmployeeService();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        seedSampleData();
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt("Enter choice: ");

            switch (choice) {
                case 1 -> handleAdd();
                case 2 -> handleViewAll();
                case 3 -> handleSearchById();
                case 4 -> handleUpdate();
                case 5 -> handleDelete();
                case 6 -> {
                    running = false;
                    System.out.println("Exiting Employee Management System.");
                }
                default -> System.out.println("Invalid choice. Select between 1 and 6.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n=== Employee Management System ===");
        System.out.println("1. Add Employee");
        System.out.println("2. View All Employees");
        System.out.println("3. Search Employee by ID");
        System.out.println("4. Update Employee");
        System.out.println("5. Delete Employee");
        System.out.println("6. Exit");
    }

    private static void handleAdd() {
        try {
            System.out.print("Name: ");
            String name = scanner.nextLine();
            System.out.print("Department: ");
            String dept = scanner.nextLine();
            System.out.print("Role: ");
            String role = scanner.nextLine();
            double salary = readDouble("Salary: ");

            Employee created = service.addEmployee(name, dept, role, salary);
            System.out.println("Added -> " + created);
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    private static void handleViewAll() {
        List<Employee> list = service.getAllEmployees();
        if (list.isEmpty()) {
            System.out.println("No employee records found.");
            return;
        }
        list.forEach(System.out::println);
    }

    private static void handleSearchById() {
        int id = readInt("Enter Employee ID: ");
        service.findById(id)
                .ifPresentOrElse(
                        emp -> System.out.println("Found -> " + emp),
                        () -> System.out.println("Employee ID " + id + " not found.")
                );
    }

    private static void handleUpdate() {
        int id = readInt("Enter Employee ID to update: ");
        if (service.findById(id).isEmpty()) {
            System.out.println("Employee ID " + id + " not found.");
            return;
        }

        System.out.print("New Name (leave blank to keep): ");
        String name = scanner.nextLine();
        System.out.print("New Department (leave blank to keep): ");
        String dept = scanner.nextLine();
        System.out.print("New Role (leave blank to keep): ");
        String role = scanner.nextLine();
        System.out.print("New Salary (leave blank to keep): ");
        String salaryInput = scanner.nextLine().trim();

        Double salary = null;
        if (!salaryInput.isEmpty()) {
            try {
                salary = Double.parseDouble(salaryInput);
            } catch (NumberFormatException e) {
                System.out.println("Invalid salary format. Update cancelled.");
                return;
            }
        }

        try {
            boolean updated = service.updateEmployee(id, name, dept, role, salary);
            System.out.println(updated ? "Employee updated." : "Update failed.");
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    private static void handleDelete() {
        int id = readInt("Enter Employee ID to delete: ");
        boolean removed = service.deleteEmployee(id);
        System.out.println(removed ? "Employee deleted." : "Employee ID " + id + " not found.");
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static void seedSampleData() {
        service.addEmployee("Aarav Kulkarni", "Engineering", "Java Developer", 650000);
        service.addEmployee("Meera Joshi", "QA", "QA Engineer", 520000);
    }
}