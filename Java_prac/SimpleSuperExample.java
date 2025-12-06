class Animal {
    void sound() {
        System.out.println("Animal makes some sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        super.sound(); // calling parent method
        System.out.println("Dog barks");
    }
}

public class SimpleSuperExample {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.sound();
    }
}
