package ss9_04;

public class Main {
    public static void main(String[] args) {

        Animal animal = new Dog();   // Declared: Animal | Actual: Dog

        animal.sound();              // OK
        // animal.wagTail();          // lỗi compile

        if (animal instanceof Dog) {
            Dog dog = (Dog) animal;  // downcasting
            dog.wagTail();           // OK
        }
    }
}
