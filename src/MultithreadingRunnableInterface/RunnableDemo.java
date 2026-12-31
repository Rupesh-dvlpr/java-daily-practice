package MultithreadingRunnableInterface;
class Test implements Runnable{
	public void run() {
		IO.println("Child thread is running");
	}
}
public class RunnableDemo {

	public static void main(String[] args) {
		
		Thread t = new Thread(new Test());
		t.start();
	}

}
