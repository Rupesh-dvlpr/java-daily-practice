package Multithreading;

class Account {
    private int balance = 20000;

    public void withdraw(int amount) {
        if (amount <= balance) {
            try { Thread.sleep(100); } catch (InterruptedException e) {}
            balance = balance - amount;
            System.out.println("Withdraw hua: " + amount);
        } else {
            System.out.println("Insufficient balance");
        }
    }
}

public class RaceCondition{
    public static void main(String[] args) {
        Account acc = new Account();
        new Thread(() -> acc.withdraw(15000)).start();
        new Thread(() -> acc.withdraw(15000)).start();
    }
}