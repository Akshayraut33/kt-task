import java.util.*;

public class SetExample {
    public static void main(String[] args) {

        Set<Integer> set = new HashSet<>();

        set.add(10);
        set.add(20);
        set.add(10);         // duplicate → ignored

        set.remove(20);      // remove()
        System.out.println("Set contains 10? " + set.contains(10));

        System.out.println("Set: " + set);
    }
}
    