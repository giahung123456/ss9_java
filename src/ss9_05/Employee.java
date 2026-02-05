package ss9_05;

public class Employee {
    public String name;
    public Employee(String name){
        this.name = name;
    }
    public int calculateSalary(){
        return 0;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                '}';
    }
}
