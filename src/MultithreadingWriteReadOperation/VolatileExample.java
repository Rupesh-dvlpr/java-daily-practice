package MultithreadingWriteReadOperation;

class SharedData{
	private volatile boolean flag = false; //read the value from main memory
	public void startThread() {
		//Writer Thread
		Thread writer = new Thread(()->{
		try {
			IO.println("Writer thread started");
			Thread.sleep(5000);
			this.flag = true;
			IO.println("Writer thread make the flag value as true");
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
	});
		
	//reader thread
		Thread reader = new Thread(()->{
			IO.println("Reader thread started!!!");
			while(!flag)//Cache memory still the value of flag is false, if not declared with volatile
			{
				
			}
			IO.println("Reader thread got the updated value");
		});
		writer.start();
		reader.start();
}}
public class VolatileExample {

	public static void main(String[] args) {
		new SharedData().startThread();

	}

}
