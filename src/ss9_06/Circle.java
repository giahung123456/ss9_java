package ss9_06;

public class Circle extends Shape {
    float radius;
    public Circle(float radius){
        this.radius=radius;
    }

    @Override
    float calculateArea() {

        return radius * radius*3.14f;
    }

    @Override
    public String toString() {
        return "Circle{" +
                "radius=" + radius +
                '}';
    }
}
