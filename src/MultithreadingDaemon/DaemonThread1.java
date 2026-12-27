package MultithreadingDaemon;

public class DaemonThread1 {

	public static void main(String[] args) {
		Thread daemonThread = new Thread(()->{
			while(true) {
				IO.println("Daemon thread is running");
				try {
					Thread.sleep(10);
				}catch(InterruptedException e) {
					e.printStackTrace();
				}
			}
		});
		
		Thread userThread = new Thread(()->{
			for(int i = 1; i<=20; i++) {
				IO.println("User thread is running "+i+" times");
				try {
					Thread.sleep(1500);
				}catch(InterruptedException e) {
					e.printStackTrace();
				}
			}
		});
		
		daemonThread.setDaemon(true);
		daemonThread.start();
		userThread.start();
	}

}
