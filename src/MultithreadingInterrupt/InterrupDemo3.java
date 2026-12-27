package MultithreadingInterrupt;

class Foo implements Runnable{
	@Override
	public synchronized void run() {
		try {
			while(!Thread.currentThread().isInterrupted()) {
				IO.println("Child thread has acquired lock");
				IO.println("After getting the lock, Child thread is sleeping");
				Thread.sleep(1000);
			}
		}catch(InterruptedException e) {
			System.err.println("Thread has interrupted");
		}finally {
			IO.println("Resource closing");
		}
	}
}
public class InterrupDemo3 {

	public static void main(String[] args) {
		Foo f1 = new Foo();
		Thread t1 = new Thread(f1);
		t1.start();
		
		try {
			Thread.sleep(9000);
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
		
		t1.interrupt();
		synchronized(f1) {
			IO.println("Main thread executed this line after getting the lock");
		}
	}

}
