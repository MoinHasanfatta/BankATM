package day6practice;

public class User extends Thread {

	// toggle Bank1 and Bank
    Bank1 bank;
    String username;

    // toggle Bank1 and Bank
    User(Bank1 bank, String username) {
        this.bank = bank;
        this.username = username;
    }

    public void run() {

        bank.withdraw(username, 250);

    }

}