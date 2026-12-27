package MultithreadingThreadGroup;
class Batch62 implements Runnable{
	@Override
	public void run() {
		String name = Thread.currentThread().getName();
		IO.println(name + " thread is running under Batch 62");
		try {
			Thread.sleep(10);
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
	}
}
public class ThreadGroupDemo2 {
	public static void main(String[] args) {
		ThreadGroup group = new ThreadGroup("Batch_62");
		Batch62 batch62 = new Batch62();
		
		Thread t1 = new Thread(group, batch62, "Child1");
		Thread t2 = new Thread(group, batch62, "Child2");
		Thread t3 = new Thread(group, batch62, "Child3");
		Thread t4 = new Thread(group, batch62, "Child4");
		
		t1.start(); t2.start(); t3.start(); t4.start();
		IO.println("Group Name is: "+group.getName());
		IO.println("Active threads are: "+group.activeCount());
	}
}
