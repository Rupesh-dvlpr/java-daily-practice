package MultithreadingAlive;

class Test extends Thread{
	@Override
	public void run() {
		IO.println("Child Thread is running");
		IO.println("It is running in a separate Stack memory");
	}
}

public class IsAliveDemo {
	public static void main(String[] args) throws InterruptedException {
		IO.println("Main Thread");
		Test t1 = new Test();
		IO.println("Is child thread started: "+t1.isAlive());
		t1.start();
		IO.println("Is child thread started and it is still alive: "+t1.isAlive());
		IO.println("Main thread is ended");
	}
	
}
