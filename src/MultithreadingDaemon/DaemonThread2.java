package MultithreadingDaemon;

public class DaemonThread2 {
	public static void main(String[] args) {
		Thread t = Thread.currentThread();
		IO.println(t.isDaemon());
		
		t.setDaemon(true);
		System.out.println(t.isDaemon()); //java.lang.IllegalThreadStateException
	}
}
