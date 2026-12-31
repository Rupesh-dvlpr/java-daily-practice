package MultithreadingSynchronization;

class MyTables {
	public static synchronized void printTable(int num) //static synchronization
	{
		for(int i=1; i<=10; i++) {
			IO.println(num+" X "+i+" = "+ num*i);
			try {
				Thread.sleep(500);
			}catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
		IO.println("===================================");
	}
}

public class StaticSynchronization {

	public static void main(String[] args) {
		
		Thread t1 = new Thread(()->{
			MyTables.printTable(5);
		});
		
		Thread t2 = new Thread(()->{
			MyTables.printTable(9);
		});
		
		Runnable r1 = ()-> MyTables.printTable(15);
		Thread t3 = new Thread(r1);
		
		t1.start(); t2.start(); t3.start();
	}

}
