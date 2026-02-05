package ss9_05;

public class OfficeEmployee extends Employee {
    public int baseSalary;
    public OfficeEmployee(String name, int baseSalary) {
        super(name);
        this.baseSalary = baseSalary;
    }

    @Override
    public int calculateSalary() {
        return baseSalary;
    }

    @Override
    public String toString() {
        return "OfficeEmployee{" +
                "baseSalary=" + baseSalary +
                ", name='" + name + '\'' +
                '}';
    }
}
