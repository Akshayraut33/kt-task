// ----- Parent Class -----
class Person {
    String name;
    int age;

    void showPersonInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

// ----- Single Inheritance: Student inherits Person -----
class Student extends Person {
    int studentId;

    void showStudentInfo() {
        System.out.println("Student ID: " + studentId);
    }
}

// ----- Multilevel Inheritance: CollegeStudent inherits Student -----
class CollegeStudent extends Student {
    String course;

    void showCourse() {
        System.out.println("Course: " + course);
    }
}

// ----- Hierarchical Inheritance: Teacher also inherits Person -----
class Teacher extends Person {
    String subject;

    void showTeacherInfo() {
        System.out.println("Subject: " + subject);
    }
}

public class InheritanceExample {
    public static void main(String[] args) {

        // ----- Single Inheritance -----
        System.out.println("=== Single Inheritance ===");
        Student s = new Student();
        s.name = "Akshay";
        s.age = 22;
        s.studentId = 101;
        s.showPersonInfo();
        s.showStudentInfo();

        // ----- Multilevel Inheritance -----
        System.out.println("\n=== Multilevel Inheritance ===");
        CollegeStudent cs = new CollegeStudent();
        cs.name = "Rohan";
        cs.age = 20;
        cs.studentId = 102;
        cs.course = "Computer Science";
        cs.showPersonInfo();
        cs.showStudentInfo();
        cs.showCourse();

        // ----- Hierarchical Inheritance ---
        System.out.println("\n=== Hierarchical Inheritance ===");
        Teacher t = new Teacher();
        t.name = "Sanjay";
        t.age = 40;
        t.subject = "Math";
        t.showPersonInfo();
        t.showTeacherInfo();
    }
}
