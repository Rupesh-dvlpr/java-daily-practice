package MultithreadingJoin;
class Even extends Thread{
	@Override
	public void run() {
		String name = Thread.currentThread().getName();
		for(int i = 2; i<=10;i+=2) {
			IO.println(i+" by "+name+" thread");
			try {
				Thread.sleep(1000);
			}catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
		
	}
}

class Odd extends Thread{
	@Override
	public void run() {
		String name = Thread.currentThread().getName();
		for(int i = 1; i<=10; i+=2) {
			IO.println(i+" by "+name+" thread");
			try {
				Thread.sleep(1000);
			}catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
		
	}
}
public class JoinDemo1 {
	public static void main(String[] args) {
		Even even = new Even();
		Odd odd = new Odd();
		even.setName("Even");
		odd.setName("Odd");
		even.start();
		try {
			even.join();
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
		IO.println("Even thread completed, main thread wake up");
		odd.start();
		try {
			odd.join();
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
		IO.println("Main thread ended!!!");
	}
}
