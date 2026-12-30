package MultithreadingSleep;

class Foo extends Thread{
	@Override
	public void run() {
		String name = Thread.currentThread().getName(); // Thread1, Thread2
		for(int i = 1; i <= 5; i++) {
			IO.println(i + " by "+name+ "thread");
			try {
				Thread.sleep(1000, 2000);//long millis, int nanos
			}catch(InterruptedException e) {
				IO.println("Exception: "+e);
			}
		}
	}
}
public class SleepDemo2 {

	public static void main(String[] args) {
		Foo f1 = new Foo();
		f1.setName("Thread1");
		f1.start();
		Foo f2 = new Foo();
		f2.setName("Thread2");
		f2.start();
	}

}
