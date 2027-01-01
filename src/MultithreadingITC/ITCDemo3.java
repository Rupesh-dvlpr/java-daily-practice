package MultithreadingITC;

class Demo extends Thread{
	int data = 0;
	@Override
	public void run() {
		synchronized(this){
			IO.println("Child thread got the lock");
			for(int i = 0; i <= 100; i++) {
				data = data + 1;
			}
			IO.println("Task is completed, sending the notification");
			notify(); //provides the notification WAITING -> BLOCKED
		}//lock is free
	}
}
public class ITCDemo3 {
	public static void main(String[] args) {
		IO.println("Main thread started");
		Demo d1 = new Demo();
		d1.start();
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		synchronized(d1) {
			IO.println("Main thread has acquired the lock");
			try {
				IO.println("Main thread is waiting here after releasing the lock");
				d1.wait();
			}catch(InterruptedException e) {
				e.printStackTrace();
			}
			IO.println("Main thread re-acquire the lock");
			IO.println(d1.data+" by main thread");
		}
	}
}
