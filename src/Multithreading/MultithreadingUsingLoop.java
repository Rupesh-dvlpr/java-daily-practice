package Multithreading;

class ChildLoop extends Thread{
	@Override
	public void run() {
		String name = Thread.currentThread().getName();
		for(int i = 1; i <= 10; i++) {
			IO.println(i + " by "+name+" thread ");
		}
	}
}
public class MultithreadingUsingLoop {
	public static void main(String[] args) {
		new ChildLoop().start();
		String name = Thread.currentThread().getName();
		for(int i = 1; i <= 10; i++) {
			IO.println(i + " by "+name+" thread ");
		}
		
		int x =1;
		do {
			IO.println("Java Multithreading");
			x++;
		}while(x<=10);
	}
}
