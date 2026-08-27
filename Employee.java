public abstract class Employee {
    protected String name;
    protected String employeeID;
    protected double baseSalary;
    protected String department;

    public Employee(String name, String id, double salary, String dept) {
        this.name = name;
        this.employeeID = id;
        this.baseSalary = salary;
        this.department = dept;
    }

    
    public abstract double calculateSalary();

    
    public void displayInfo() {
        System.out.println(name + " (" + employeeID + ") - " + department);
    }

    
    public String getName() { 
        return name; 
    }

    public double getSalary() {
        return calculateSalary();
    }
}