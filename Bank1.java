package day6practice;

public class Bank1 {
	int balance = 1500;

	public synchronized void withdraw(String name, int amount) {

		System.out.println(name + " inserted ATM card...");

		for (int i = 1; i <= 5; i++) {

			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}

	System.out.println("Transaction Processing... " + (i * 100 / 5) + "%");
		}

		if (balance >= amount) {
			balance -= amount;
			System.out.println(name + " collected Rs." + amount);
			System.out.println("Remaining Balance = Rs." + balance);
		} else {
			System.out.println(name + " Transaction Failed! Insufficient Balance.");
		}

	}
}
