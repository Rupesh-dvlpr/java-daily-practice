package MultithreadingFinalize;
//Calling finalize() method on a particular object is an indication that object is eligible for gc
record Product(Integer id, String name) {
	@Override
	public void finalize() {
		IO.println("Close the resources which are attached with objects");
		IO.println("Finalize method is invoked");
	}
}
public class FinalDemo {

	public static void main(String[] args) {
		Product p1 = new Product(111,"lapotp");
		IO.println(p1);
		p1 = null;
		System.gc();
		try {
			Thread.sleep(1000);
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
		IO.println(p1);
	}

}
