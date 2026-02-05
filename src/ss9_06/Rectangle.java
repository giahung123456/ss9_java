package ss9_06;

public class Rectangle extends Shape {
    float width;
    float height;
    public Rectangle(float width, float height) {
        this.width = width;
        this.height = height;
    }
    public Rectangle(float side){
        this.width = side;
        this.height = side;
    }

    @Override
    float calculateArea() {
        return width * height;
    }

    @Override
    public String toString() {
        return "Rectangle{" +
                "width=" + width +
                ", height=" + height +
                '}';
    }
}
