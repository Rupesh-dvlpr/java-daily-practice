package MultithreadingRunnableInterface;

public class AnnonymousInnerClassUsingThreadClassConstructor {
	public static void main(String[] args) {
		Thread t1 = new Thread(new Runnable() {
			@Override
			public void run() {
				String name = Thread.currentThread().getName();
				IO.println("Current thread Name is: "+name);
			}
		},"Child1");
		t1.start();
	}
}
