package MultithreadingAnonymousInnerClass;

public class AnonymousInnerWithRef {

	public static void main(String[] args) {
		Thread thread = new Thread(){
			@Override
			public void run() {
				String name = Thread.currentThread().getName();
				IO.println("Thread Name is : "+name);
			}
		};
		
		thread.start();

	}

}
