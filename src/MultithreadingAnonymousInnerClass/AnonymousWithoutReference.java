package MultithreadingAnonymousInnerClass;

public class AnonymousWithoutReference {

	public static void main(String[] args) {
		new Thread() {
			@Override
			public void run() {
			String name = Thread.currentThread().getName();
			IO.println("Running thread name is : "+name);
			}
		}.start();

	}

}
