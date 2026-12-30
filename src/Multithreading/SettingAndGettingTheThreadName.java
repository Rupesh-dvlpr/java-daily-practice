package Multithreading;

class Test extends Thread{
	public void run() {
		String name = Thread.currentThread().getName();
		for(int i= 0; i<11; i++) {
			IO.println("Thread Name is: "+name);
		
		}
	}
}
public class SettingAndGettingTheThreadName {

	public static void main(String[] args) {
		Test t1 = new Test();
		Test t2 = new Test();
		t1.setName("Child 1");
		t2.setName("Child 2");
		t1.start();
		t2.start();
	}

}
