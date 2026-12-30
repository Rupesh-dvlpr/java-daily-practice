package Multithreading;
class A extends Thread{
	
}
public class ThreadId {

	public static void main(String[] args) {
	Thread thread = Thread.currentThread();
	IO.println("Main thread id is: "+thread.getId());//getId is deprecated in jdk 19
	IO.println("Main thread id is: "+thread.threadId());
	
	A a1 = new A();
	IO.println("ID of child Thread "+a1.threadId());

	}

}
