package MultithreadingITC;
//program that describes, If we don't have proper communication between two threads then output is un-predictable
class Test extends Thread{
	int data = 0;
	@Override
	public void run() {
		for(int i =  1; i <=5; i++) {
			data = data+i;
			try {
				Thread.sleep(100);
			}catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}
public class ITCDemo2 {
	void main() throws InterruptedException{
		Test t1 = new Test();
		t1.start();
		Thread.sleep(100);
		IO.println(t1.data +" by main thread");
	}
}
