package MultithreadingSynchronization;

class Restaurant{
	public void placeOrder(String foodName) {
		String name = Thread.currentThread().getName();
		System.err.println(name + " is selecting "+foodName+" from the menu");
		try {
			Thread.sleep(1000);
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
		
		synchronized(this) {
			IO.println("..............................");
			IO.println("Waiter has taken "+ foodName+" order form "+name);
			IO.println("chef is preparing "+foodName);
			try {
				Thread.sleep(5000);
			}catch(InterruptedException e){
				e.printStackTrace();
			}
			IO.println(foodName + " is ready");
			IO.println("waiter is serving the "+foodName+" to "+name);
			IO.println("..............................................");
		}
		
	}
}
public class BlockLevelSynchronization {

	public static void main(String[] args) {
		Restaurant restaurant = new Restaurant();
		Thread scott = new Thread(()->restaurant.placeOrder("Butter chicken"),"Scott");
		Thread alen = new Thread(()->restaurant.placeOrder("Chicken Biryani"), "Alen");
		Thread smith = new Thread(()->restaurant.placeOrder("Veg Biryani"),"Smith");
		
		scott.start(); alen.start(); smith.start();
	}

}
