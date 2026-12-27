package Multithreading;

public class ThreadYield {

	public static void main(String[] args) {
		for (int i = 1; i <= 5; i++) {
		    System.out.println(Thread.currentThread().getName() + " : " + i);
		    Thread.yield();
		}
	}

}
