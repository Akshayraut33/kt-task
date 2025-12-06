public class WildcardExample1 {

    public static void printList(java.util.List<?> list) {
        for (Object obj : list) {
            System.out.println(obj);
        }
    }

    public static void main(String[] args) {
        printList(java.util.Arrays.asList(1, 2, 3));
        printList(java.util.Arrays.asList("A", "B", "C"));
    }
}
