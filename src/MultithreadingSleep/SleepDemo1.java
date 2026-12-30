package MultithreadingSleep;

class Test extends Thread{
	@Override
	public void run() {
		String name = Thread.currentThread().getName();
		for(int i = 1; i <= 10; i++) {
			IO.println(i + " by " + name +" thread id "+threadId());
			try {
				Thread.sleep(1000);
			}catch(InterruptedException e) {
				IO.println("Thread is interrupted "+e);
			}
		}
	}
}
public class SleepDemo1 {

	public static void main(String[] args) {
		Test t1 = new Test();
		t1.setName("Child1");
		t1.start();
		Test t2  = new Test();
		t2.setName("Child2");
		t2.start();
		Test t3 = new Test();
		t3.setName("Child3");
		t3.start();

	}

}
