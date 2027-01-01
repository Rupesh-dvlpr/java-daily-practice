package MultithreadingITC;
//WAP to show that if we want to use wait() method, synchronized area is complusory
public class ITCDemo1 {
 public static void main(String[] args) {
	 try {
		 Object obj = new Object();
		 obj.wait();
	 }catch(InterruptedException e) {
		 e.printStackTrace();//Exception in thread "main" java.lang.IllegalMonitorStateException: current thread is not owner
	
	 }
 }
}
