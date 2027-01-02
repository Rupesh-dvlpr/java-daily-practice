package MultithreadingDeadLock;

public class DeadlockExample {

	public static void main(String[] args) {
		String resource1 = new String("Java"); //(R1)
		String resource2 = new String("HTML"); //(R2)
		//t1 tries to lock resource1(r1) then resource(R2)
		Thread t1 = new Thread() {
			@Override 
			public void run() {
				synchronized(resource1) {
					IO.println("Thread1: locked resource 1");
					try {
						Thread.sleep(1000);
					}catch(Exception e) {
						
					}
					
					//t1 thread is waiting here for lock2 (BLOCKED STATE)
					synchronized(resource2)//Nested synchronized block
					{
						IO.println("Thread2: locked resource 2");
					}
				}
			}
		};
		
		//t2 tries to lock resource2 then resource1
		Thread t2 = new Thread() {
			@Override
			public void run() {
				synchronized(resource2) {
					IO.println("Thread 2: locked resource 2");
					try {
						Thread.sleep(1000);
					}catch(Exception e) {
						//t2 thread will wait for R1 (Resource1) [BLOCKED STATE]
						synchronized(resource1)//Nested synchronized block
						{
							IO.println("Thread2: locked resource1");
						}
					}
				}
			}
		};
		t1.start();
		t2.start();
	}

}
