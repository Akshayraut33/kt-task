public class ThreadSleepExample {
    public static void main(String[] args) throws InterruptedException {

        for (int i = 1; i <= 3; i++) {
            System.out.println("Count: " + i);
            Thread.sleep(1000);  // pause for 1 second
        }
    }
}
