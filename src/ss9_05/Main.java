package ss9_05;

public class Main {
    public static void main(String[] args) {
        Employee a=new OfficeEmployee("a",2000);
        Employee b=new ProductionEmployee("b",3,4000);
        Employee c=new ProductionEmployee("c",5,6000);
        Employee[] list={a,b,c};
        int salary=0;
        for(Employee e:list){
            System.out.println(e.name);
           if(e instanceof OfficeEmployee){
               OfficeEmployee e1=(OfficeEmployee)e;
               System.out.println(e1.baseSalary);
           }else if(e instanceof ProductionEmployee){
               ProductionEmployee e1=(ProductionEmployee)e;
               System.out.println(e1.numOfProducts);
               System.out.println(e1.price);
           }

            salary+=e.calculateSalary();
        }
        System.out.println(salary);
    }
}
