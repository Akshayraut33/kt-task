import java.util.*;

public class ListExample {
    public static void main(String[] args) {

        List<String> list = new ArrayList<>();

        list.add("Akshay");        // add()
        list.add("Rohan");
        list.add("Soham");

        list.remove("Rohan");      // remove()
        list.set(0, "Akki");       // set()
        String name = list.get(1); // get()

        System.out.println("List: " + list);
        System.out.println("Second Element: " + name);
        System.out.println("Contains Soham? " + list.contains("Soham"));
    }
}
