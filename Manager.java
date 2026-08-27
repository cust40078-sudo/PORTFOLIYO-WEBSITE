public class Manager extends Employee {
    private double managerBonus;

    public Manager(String name, String id, double salary, double bonus) {
        super(name, id, salary, "Management");
        this.managerBonus = bonus;
    }

    @Override
    public double calculateSalary() {
        
        return baseSalary + managerBonus;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Manager Bonus: " + managerBonus);
    }
}