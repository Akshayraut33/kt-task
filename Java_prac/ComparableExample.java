import java.util.*;

class Student implements Comparable<Student> {
    int age;
    String name;

    Student(int age, String name) {
        this.age = age;
        this.name = name;
    }

    // Implementing compareTo()
    @Override
    public int compareTo(Student other) {
        return this.age - other.age; // ascending order
    }

    @Override
    public String toString() {
        return name + " - " + age;
    }
}

public class ComparableExample {
    public static void main(String[] args) {

        ArrayList<Student> list = new ArrayList<>();
        list.add(new Student(22, "Akshay"));
        list.add(new Student(20, "Rohan"));
        list.add(new Student(25, "Soham"));

        Collections.sort(list); // sorts using compareTo()

        System.out.println(list);
    }
}

