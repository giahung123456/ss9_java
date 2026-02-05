package ss9_01;

public class Student extends Person {
    String id;
    int score;

    public Student(String id,String name, int age, int score) {
        super(name,age);
        this.id = id;
        this.score = score;
    }

    @Override
    public void display() {
        System.out.println("id: " + id);
//        System.out.println("Name: " + name);
//        System.out.println("Age: " + age);
        Student.super.display();
        System.out.println("Score: " + score);
    }
}
