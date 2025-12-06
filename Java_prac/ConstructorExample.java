class Student {

    String name;
    int age;
    int[] marks; // array to store marks

    // 1. Default Constructor
    Student() {
        name = "Not Assigned";
        age = 0;
        marks = new int[]{0, 0, 0};
    }

    // 2. Parameterized Constructor
    Student(String name, int age, int[] marks) {
        this.name = name;
        this.age = age;

        // Copying array to avoid direct reference
        this.marks = new int[marks.length];
        for (int i = 0; i < marks.length; i++) {
            this.marks[i] = marks[i];
        }
    }

    // 3. Copy Constructor (Custom)
    Student(Student other) {
        this.name = other.name;
        this.age = other.age;

        this.marks = new int[other.marks.length];
        for (int i = 0; i < other.marks.length; i++) {
            this.marks[i] = other.marks[i];
        }
    }

    void showDetails() {
        System.out.println("Name: " + name.toUpperCase()); // String method
        System.out.println("Age: " + age);

        System.out.print("Marks: ");
        for (int mark : marks) {
            System.out.print(mark + " ");
        }
        System.out.println();
    }
}

public class ConstructorExample {
    public static void main(String[] args) {

        // Using parameterized constructor
        int[] arr = {85, 90, 92};
        Student s1 = new Student("Akshay", 22, arr);

        // Using default constructor
        Student s2 = new Student();

        // Using copy constructor
        Student s3 = new Student(s1);

        System.out.println("---- Student 1 ----");
        s1.showDetails();

        System.out.println("\n---- Student 2 ----");
        s2.showDetails();

        System.out.println("\n---- Student 3 (Copy of Student 1) ----");
        s3.showDetails();

        // -------- STRING METHODS (Just Information) --------
        String msg = "Java Programming";

        System.out.println("\n--- String Methods Info ---");
        System.out.println("Length: " + msg.length());
        System.out.println("Uppercase: " + msg.toUpperCase());
        System.out.println("Lowercase: " + msg.toLowerCase());
        System.out.println("Substring(5): " + msg.substring(5));
        System.out.println("Contains 'Program': " + msg.contains("Program"));
    }
}
