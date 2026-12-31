package MultithreadingRunnableInterface;

public class RunnableUsingAnonymousInnerClass {

	public static void main(String[] args) {
		Runnable r1 = new Runnable() {
			@Override
			public void run() {
				String name = Thread.currentThread().getName();
				IO.println("Current Thread is: "+name);
			}
		};
		
		Thread t1 = new Thread(r1,"child1");
		t1.start();

	}

}
