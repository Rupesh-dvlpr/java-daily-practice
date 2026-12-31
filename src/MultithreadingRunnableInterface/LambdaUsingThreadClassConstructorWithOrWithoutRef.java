package MultithreadingRunnableInterface;

public class LambdaUsingThreadClassConstructorWithOrWithoutRef {

	public static void main(String[] args) {
		Thread t1 = new Thread(()->{
			String name = Thread.currentThread().getName();
			IO.println(name + " is the referenced thread");
		},"child1");
		
		t1.start();
		
		new Thread(()->{
			String name = Thread.currentThread().getName();
			IO.println(name + " is without the referenced thread");
		},"Child2").start();

	}

}
