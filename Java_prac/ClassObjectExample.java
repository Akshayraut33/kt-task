// Creating a class
class Student {

    // Instance variables (state)
    String name;
    int age;

    // Constructor (initializes object)
    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method (behavior)
    void showDetails() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

public class ClassObjectExample {
    public static void main(String[] args) {

        // Creating objects
        Student s1 = new Student("Akshay", 22);
        Student s2 = new Student("Rohan", 21);

        // Calling methods using objects
        s1.showDetails();
        s2.showDetails();
    }
}
