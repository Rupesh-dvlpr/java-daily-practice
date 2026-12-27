package MultithreadingInterrupt;

class Interrupt extends Thread{
	@Override
	public void run() {
		boolean isInterrupted = Thread.currentThread().isInterrupted();
		IO.println("Is thread Interrupted :"+isInterrupted);
		
		for(int i = 1; i <= 5; i++) {
			System.out.println(i);
			
			try {
				Thread.sleep(5000);//InterruptedException + isInterrupted => false
			}catch(InterruptedException e) {
				IO.println("Thread has Interrupted");
				Thread.currentThread().interrupt(); //isInterrupted = true
			}
		}
	}
}
public class InterruptDemo2 {
	public static void main(String[] args) {
		Interrupt it = new Interrupt();
		it.start();
		it.interrupt(); //main thread is interrupting the child thread
	}
}
