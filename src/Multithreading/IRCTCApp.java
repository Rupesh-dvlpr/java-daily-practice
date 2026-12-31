package Multithreading;
//This program shows the race condition problem 1 seat is alloted to many people
class Client implements Runnable{
	private int availableSeat = 1;
	private int wantedSeat;
	public Client(int wantedSeat) {
		this.wantedSeat = wantedSeat;
	}
	
	@Override
	public void run() {
		if(wantedSeat<=availableSeat) {
			String name = Thread.currentThread().getName();
			IO.println(wantedSeat+"seat alloted successfully for "+name);
			availableSeat = availableSeat-wantedSeat;
		}else {
			String name = Thread.currentThread().getName();
			System.err.println("Sorry!!! "+name+" Seat is not available");
		}
	}
}
public class IRCTCApp {

	public static void main(String[] args) {
		Client client = new Client(1);
		Thread scott = new Thread(client, "Mr Scott");
		scott.start();
		Thread smith = new Thread(client, "Mr Smith");
		smith.start();
	}

}
