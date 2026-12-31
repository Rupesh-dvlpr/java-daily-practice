package MultithreadingRunnableInterface;


class Tatkal implements Runnable{
	public void run() {
		String name = Thread.currentThread().getName();
		IO.println(name+" has booked the tatkal Ticket");
	}
}

class PremiumTatkal implements Runnable{
	public void run() {
		String name = Thread.currentThread().getName();
		IO.println(name+" has booked the tatkal Ticket");
	}
}

class GeneralTicket implements Runnable{
	public void run() {
		String name = Thread.currentThread().getName();
		IO.println(name + " has booked the general Ticket");
	}
}
public class AssigningTarget {

	public static void main(String[] args) {
		Tatkal tatkal = new Tatkal();
		PremiumTatkal premium = new PremiumTatkal();
		GeneralTicket general = new GeneralTicket();
		
		Thread scott = new Thread(tatkal, "Mr Scott");
		scott.start();
		
		Thread smith = new Thread(premium, "Mr Smith");
		smith.start();
		
		Thread john = new Thread(general, "Mr john");
		john.start();

	}

}
