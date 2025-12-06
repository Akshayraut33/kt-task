public class WildcardExample3 {

    public static void addIntegers(java.util.List<? super Integer> list) {
        list.add(100);
        list.add(200);
    }

    public static void main(String[] args) {
        java.util.List<Object> list = new java.util.ArrayList<>();
        addIntegers(list);
        System.out.println(list);
    }
}
