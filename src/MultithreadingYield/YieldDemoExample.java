package MultithreadingYield;
class Test implements Runnable{
	@Override
	public void run() {
		String name = Thread.currentThread().getName();
		for(int i=1; i<=10;i++) {
			IO.println(i +" by "+name+" thread");
			if(name.equals("child1")) {
				Thread.yield(); //give the chance to child2
			}
		}
	}
}
public class YieldDemoExample {

	public static void main(String[] args) {
		Test test = new Test();
		Thread t1 = new Thread(test , "child1");
		Thread t2 = new Thread(test, "child2");
		t1.start(); t2.start();
	}

}
