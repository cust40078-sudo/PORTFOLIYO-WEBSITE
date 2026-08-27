public class HR extends Employee {

    public HR(String name, String id, double salary) {
        super(name, id, salary, "HR");
    }

    @Override
    public double calculateSalary() {
        
        return baseSalary + (baseSalary * 0.05);
    }
}