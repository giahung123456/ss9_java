package ss9_03;

public class Main {
    public static void main(String[] args) {
        Employee giamDoc=new Manager("a",2000,"BE");
        giamDoc.display();
        System.out.println("Giam Doc Salary is: "+giamDoc.getSalary());

        giamDoc.getSalary();
    }
}
