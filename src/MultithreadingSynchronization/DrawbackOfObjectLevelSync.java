package MultithreadingSynchronization;
//this program shows that Synchronization logic will not work with multiple objects


//If we want to take the lock from the class use
//synchronized(MyClass.class){} taking the lock from the class ----> refer this class MultithreadingSynchronization.StaticSynchronization
class Tables {
	public synchronized void printTable(int num) {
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
public class DrawbackOfObjectLevelSync {
	
	public static void main(String[] args) {
		Tables obj1 = new Tables(); //lock 1
		Tables obj2 = new Tables(); //lock 2
		
		Thread t1 = new Thread(()->{
			obj1.printTable(5);
		});
		t1.start();
		new Thread(()->{
			obj1.printTable(9);
		}).start();
		
		new Thread(()->{
			obj2.printTable(15);
		}).start();
		
		new Thread(()->{
			obj2.printTable(7);
		}).start();
	}

}
