class Pair<K, V> {
    K key;
    V value;

    Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    void show() {
        System.out.println(key + " : " + value);
    }
}

public class MultiGenericExample {
    public static void main(String[] args) {
        Pair<String, Integer> p = new Pair<>("Age", 22);
        p.show();
    }
}
