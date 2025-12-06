public class VariableExample {

    // Instance variable (belongs to the object)
    int instanceCount = 5;

    // Static variable (shared by all objects)
    static String courseName = "Java Programming";

    public void showDetails() {
        // Local variable (exists only inside method)
        int localNumber = 10;

        System.out.println("Local Variable: " + localNumber);
        System.out.println("Instance Variable: " + instanceCount);
        System.out.println("Static Variable: " + courseName);
    }

    public static void main(String[] args) {
        VariableExample obj = new VariableExample();
        obj.showDetails();
    }
}
