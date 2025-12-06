class Calculator<T extends Number> {
    T num;

    Calculator(T num) {
        this.num = num;
    }

    void show() {
        System.out.println("Number: " + num);
    }
}

public class BoundedExample {
    public static void main(String[] args) {
        Calculator<Integer> c1 = new Calculator<>(10);
        Calculator<Double> c2 = new Calculator<>(15.5);

        c1.show();
        c2.show();

        // Calculator<String> c3 = new Calculator<>("Hello"); // ❌ Not allowed
    }
}
