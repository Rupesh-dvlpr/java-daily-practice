package Multithreading;

public class LifeCycle {
    public static void main(String[] args) throws InterruptedException {
        Thread t = new Thread(() -> {
            try { Thread.sleep(1000); } catch (InterruptedException e) {}
        });

        System.out.println(t.getState());  // NEW
        t.start();
        System.out.println(t.getState());  // RUNNABLE
        Thread.sleep(200);
        System.out.println(t.getState());  // TIMED_WAITING
        t.join();
        System.out.println(t.getState());  // TERMINATED
    }
}
