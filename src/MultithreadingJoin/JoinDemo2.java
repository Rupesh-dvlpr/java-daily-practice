package MultithreadingJoin;

public class JoinDemo2 {

	public static void main(String[] args) {
		IO.println("main thread started!!!");
		Thread t = new Thread();
		for(int i = 1; i <= 10; i++) {
			IO.println(i + " by "+ t.getName()+"thread");
			try {
				t.join();//DeadLock [ Main thread is waiting here main thread to complete]
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
		}
		IO.println("Main thread ended!!!");
	}

}
