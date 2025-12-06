// First interface
interface A {
    void showA();
}

// Second interface
interface B {
    void showB();
}

// Class implementing BOTH interfaces (multiple inheritance)
class C implements A, B {

    @Override
    public void showA() {
        System.out.println("Show A from interface A");
    }

    @Override
    public void showB() {
        System.out.println("Show B from interface B");
    }
}

public class MultipleInheritanceExample {
    public static void main(String[] args) {
        C obj = new C();
        obj.showA();
        obj.showB();
    }
}
