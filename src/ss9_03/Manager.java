package ss9_03;

public class Manager extends Employee {
  private String department;
  public Manager(String name, float salary, String department) {
     super(name, salary);
     this.department=department;
  }

    public String getDepartment() {
        return department;
    }

    @Override
    public void display() {

        super.display();
        System.out.println("Phong ban: "+department);
    }
}
