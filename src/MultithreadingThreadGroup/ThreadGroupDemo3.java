package MultithreadingThreadGroup;

class Tatkal implements Runnable{
	private String userName;
	public Tatkal(String name){
		userName = name;
	}
	
	@Override
	public void run() {
		String name = Thread.currentThread().getName();
		IO.println(name + " has booked the ticket under "+userName+" Scheme");
	}
}

class PremiumTatkal implements Runnable{
	private String userName;
	public PremiumTatkal(String name) {
		userName = name;
	}
	
	@Override
	public void run() {
		String name = Thread.currentThread().getName();
		IO.println(name + " has booked the ticket under "+userName+" Scheme");
	}
}


public class ThreadGroupDemo3 {

	public static void main(String[] args) {
		ThreadGroup  tatkal = new ThreadGroup("Tatkal");
		Tatkal tatkalDemo = new Tatkal(tatkal.getName());
		
		Thread scott = new Thread(tatkal, tatkalDemo, "Mr Scott");
		Thread smith = new Thread(tatkal, tatkalDemo, "Mr Smith");
		
		ThreadGroup premiumTatkal = new ThreadGroup("Premium Tatkal");
		PremiumTatkal premium = new PremiumTatkal(premiumTatkal.getName());
		
		Thread alen = new Thread(premiumTatkal, premium, "Mr Alen");
		Thread john = new Thread(premiumTatkal, premium, "Mr John");
		
		scott.start();
		smith.start();
		alen.start();
		john.start();

	}

}
