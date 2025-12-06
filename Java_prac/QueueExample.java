import java.util.*;

public class QueueExample {
    public static void main(String[] args) {

        Queue<String> queue = new LinkedList<>();

        queue.offer("A");   // offer() = add element
        queue.offer("B");
        queue.offer("C");

        System.out.println(queue.peek());   // peek() = check first
        System.out.println(queue.poll());   // poll() = remove first

        System.out.println("Queue: " + queue);
    }
}
