package MultithreadingThreadGroup;

public class ThreadGorupDemo4 {

	public static void main(String[] args) {
		Thread t = Thread.currentThread();
		IO.println(t.toString()); //Thread[#3, main, 5, main]
		
		t.setName("Parent");
		t.setPriority(Thread.MAX_PRIORITY);
		IO.println(t.toString()); //Thread[#3, Parent, 10, main]
	}

}
