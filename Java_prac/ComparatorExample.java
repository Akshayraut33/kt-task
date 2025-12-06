import java.util.*;

// Student class (NO compareTo here)
class Student {
    int age;
    String name;

    Student(int age, String name) {
        this.age = age;
        this.name = name;
    }

    @Override
    public String toString() {
        return name + " - " + age;
    }
}

// Comparator for sorting by age
class AgeComparator implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        return s1.age - s2.age;   // ascending order
    }
}

// Comparator for sorting by name
class NameComparator implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        return s1.name.compareTo(s2.name);
    }
}

public class ComparatorExample {
    public static void main(String[] args) {

        ArrayList<Student> list = new ArrayList<>();
        list.add(new Student(22, "Akshay"));
        list.add(new Student(20, "Rohan"));
        list.add(new Student(25, "Soham"));

        System.out.println("Sort by Age:");
        Collections.sort(list, new AgeComparator());
        System.out.println(list);

        System.out.println("\nSort by Name:");
        Collections.sort(list, new NameComparator());
        System.out.println(list);
    }
}
