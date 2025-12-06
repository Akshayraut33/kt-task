interface Container<T> {
    T getValue();
}

class StringContainer implements Container<String> {
    public String getValue() {
        return "Hello World";
    }
}

public class GenericInterfaceExample {
    public static void main(String[] args) {
        Container<String> c = new StringContainer();
        System.out.println(c.getValue());
    }
}
