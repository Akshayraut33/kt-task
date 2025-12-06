import java.util.*;

public class StackExample {
    public static void main(String[] args) {

        Stack<Integer> stack = new Stack<>();

        stack.push(10);       // push()
        stack.push(20);
        stack.push(30);

        System.out.println(stack.peek());   // peek()
        System.out.println(stack.pop());    // pop()

        System.out.println("Stack: " + stack);
    }
}
