// Abstract parent class
abstract class Animal {

    // Abstract method (no body)
    abstract void sound();

    // Normal method
    void eat() {
        System.out.println("Animal is eating...");
    }
}

// Child class implementing abstract method
class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

public class AbstractExample {
    public static void main(String[] args) {

        // Animal a = new Animal(); // NOT allowed (abstract class)

        Dog d = new Dog();
        d.sound();  // overridden abstract method
        d.eat();    // normal method from abstract class
    }
}
