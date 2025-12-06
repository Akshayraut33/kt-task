import java.util.*;

public class LinkedListExample {
    public static void main(String[] args) {

        LinkedList<String> ll = new LinkedList<>();

        ll.add("A");
        ll.addFirst("Start");     // addFirst()
        ll.addLast("End");        // addLast()

        ll.removeFirst();         // removeFirst()

        System.out.println("LinkedList: " + ll);
    }
}
