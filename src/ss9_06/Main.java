package ss9_06;

public class Main {
    public static void main(String[] args) {
    Shape a=new Circle(3);
    Shape b=new Rectangle(4,5);
    Shape c=new Rectangle(6);
    Shape[] d ={a,b,c};
    float dienTich=0;
    for (Shape s : d) {
        if (s instanceof Circle) {
            Circle sc=(Circle) s;
            System.out.println("hinh tron,canh :"+sc.radius);
            dienTich+=sc.calculateArea();
        }else if (s instanceof Rectangle) {
            Rectangle sr=(Rectangle) s;
            dienTich+=sr.calculateArea();
            if(sr.height==sr.width){
                System.out.println("hinh vuong, canh :"+sr.height);
            }else {
                System.out.printf("hinh chu nhat , dai:%.2f ,rong:%.2f\n",sr.height,sr.width);

            }
        }
    }
    System.out.println(dienTich);
    }
}
