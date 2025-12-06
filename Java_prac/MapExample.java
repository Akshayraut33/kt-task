import java.util.*;

public class MapExample {
    public static void main(String[] args) {

        Map<Integer, String> map = new HashMap<>();

        map.put(1, "Akshay");     // put()
        map.put(2, "Rohan");
        map.put(3, "Soham");

        System.out.println(map.get(2));    // get()

        map.remove(3);                     // remove()

        System.out.println("Keys: " + map.keySet());
        System.out.println("Values: " + map.values());
        System.out.println("Entries: " + map.entrySet());
    }
}
