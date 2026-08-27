import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class EmployeeApp {
    private ArrayList<Employee> employees;

    public EmployeeApp() {
        employees = new ArrayList<Employee>();
    }

    public void addEmployee(Employee emp) {
        try {
            if (emp.baseSalary <= 0) {
                throw new IllegalArgumentException("Salary must be positive!");
            }
            employees.add(emp);
            System.out.println("Employee added!");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void displayAllEmployees() {
        System.out.println("\nID     Name            Salary");
        System.out.println("--------------------------------");
        for (Employee e : employees) {
            System.out.printf("%-6s %-15s %,.0f%n", e.employeeID, e.getName(), e.getSalary());
        }
    }

    public void sortBySalary() {
        Collections.sort(employees, new Comparator<Employee>() {
            public int compare(Employee a, Employee b) {
                return Double.compare(a.getSalary(), b.getSalary());
            }
        });
        System.out.println("Sorted by salary!");
    }

    public static void main(String[] args) {
        EmployeeApp app = new EmployeeApp();

    
        app.addEmployee(new Manager("Ahmed", "M001", 50000, 10000));
        app.addEmployee(new Developer("Ali", "D001", 40000, 6));
        app.addEmployee(new Developer("Sara", "D002", 35000, 3));
        app.addEmployee(new HR("John", "H001", 30000));

        
        app.addEmployee(new HR("Invalid", "H002", -5000));

        System.out.println("\n--- Initial List ---");
        app.displayAllEmployees();

        System.out.println("\n--- Sorting ---");
        app.sortBySalary();
        app.displayAllEmployees();
    }
}