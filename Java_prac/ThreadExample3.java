public class ThreadExample3 {
    public static void main(String[] args) {

        Thread t = new Thread(() -> {
            System.out.println("Thread using Lambda!");
        });

        t.start();
    }
}
