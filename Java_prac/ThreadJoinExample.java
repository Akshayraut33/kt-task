class Worker extends Thread {
    public void run() {
        System.out.println("Work started...");
        try { Thread.sleep(2000); } catch (Exception e) {}
        System.out.println("Work completed!");
    }
}

public class ThreadJoinExample {
    public static void main(String[] args) throws InterruptedException {

        Worker w = new Worker();
        w.start();

        w.join(); // main thread waits until w finishes

        System.out.println("Main thread continues...");
    }
}
