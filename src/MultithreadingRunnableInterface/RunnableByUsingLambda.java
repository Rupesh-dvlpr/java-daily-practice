package MultithreadingRunnableInterface;

public class RunnableByUsingLambda {

	public static void main(String[] args) {
		Runnable r1 = ()->{
			String name = Thread.currentThread().getName();
			IO.println(name + " is the current running thread");
		};
		
		Thread t1 = new Thread(r1,"child1");
		t1.start();
	}

}
