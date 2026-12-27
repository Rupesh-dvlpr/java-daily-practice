package MultithreadingSynchronization;

class Demo extends Thread {
    int data = 0;
    boolean done = false;

    public void run() {
        synchronized (this) {
            for (int i = 1; i <= 10; i++) data += i;
            done = true;
            notify();
        }
    }
}

public class InterThreadCommunication {
    public static void main(String[] args) throws InterruptedException {
        Demo d = new Demo();
        d.start();

        synchronized (d) {
            while (!d.done) d.wait();
            System.out.println(d.data);   // 55
        }
    }
}