class Animal {
    String type = "General Animal";

    // Parent class method
    void sound() {
        System.out.println("Animal makes a sound");
    }

    // Parent constructor
    Animal() {
        System.out.println("Animal Constructor Called");
    }
}

class Dog extends Animal {
    String type = "Dog";

    // Child constructor using super()
    Dog() {
        super(); // calling parent constructor
        System.out.println("Dog Constructor Called");
    }

    // Overriding parent method
    @Override
    void sound() {
        super.sound(); // calling parent method
        System.out.println("Dog barks");
    }

    void showTypes() {
        System.out.println("Child type: " + type);
        System.out.println("Parent type: " + super.type); // accessing parent variable
    }
}

public class SuperExample {
    public static void main(String[] args) {
        Dog d = new Dog();

        System.out.println("\n--- Method Overriding Output ---");
        d.sound();

        System.out.println("\n--- Accessing Variables Using super ---");
        d.showTypes();
    }
}
