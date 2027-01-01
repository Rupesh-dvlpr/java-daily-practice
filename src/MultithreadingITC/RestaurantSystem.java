package MultithreadingITC;

class Restaurant{
	private String name;
	private String order;
	private boolean isOrderReady = false; //Initial Order Status
	
	public Restaurant(String name) {
		this.name = name;
	}
	
	public boolean isOrderReady() {
		return isOrderReady;
	}
	public synchronized void placeOrder(String order) {
		this.order = order;
		prepareOrder();
		if(isOrderReady) {
			IO.println("Chef: "+this.order+" is ready!");
			notifyAll();
		}
	}
	
	public synchronized void prepareOrder() {
		IO.println("Chef: Preparing "+order);
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		isOrderReady = true;
	}
	
	public String getRestaurantName() {
		return name;
	}
}


class Waiter extends Thread{
	Restaurant restaurant;
	String orderName;
	
	public Waiter(Restaurant restaurant) {
		this.restaurant = restaurant;
	}
	
	public void acceptOrder(String orderName) {
		this.orderName = orderName;
	}
	
	@Override
	public void run() {
		synchronized(this) {
			IO.println("Waiter: Placed order for " +orderName);
			restaurant.placeOrder(orderName);
		}
	}
}


public class RestaurantSystem {

	public static void main(String[] args) {
		Restaurant r1 = new Restaurant("KFC");
		Waiter w1 = new Waiter(r1);
		synchronized(r1) {
			w1.acceptOrder("Dosa");
			w1.start();
			try {
				while(!r1.isOrderReady()) {
				r1.wait();
				}
			} catch (InterruptedException e) {
				 Thread.currentThread().interrupt();
			     return;
			}
			IO.println("Waiter: Serving the "+w1.orderName);	
		}

	}

}
