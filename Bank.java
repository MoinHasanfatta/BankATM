package day6practice;

public class Bank {

    int balance = 1000;

    public synchronized void withdraw(String name, int amount) {

        System.out.println("\n" + name + " is requesting Rs." + amount);

        try {

//            System.out.println("Loading 20%...");
//            Thread.sleep(1000);
//
//            System.out.println("Loading 40%...");
//            Thread.sleep(1000);
//
//            System.out.println("Loading 60%...");
//            Thread.sleep(1000);
//
//            System.out.println("Loading 80%...");
//            Thread.sleep(1000);
//
//            System.out.println("Loading 100%...");
//            Thread.sleep(1000);
        	for (int i = 1; i <= 5; i++) {

        	    try {
        	        Thread.sleep(1000);
        	    } catch (InterruptedException e) {
        	        e.printStackTrace();
        	    }

        	   System.out.println("Processing... " + (i * 100 / 5) + "%");
        	}

        } catch (Exception e) {
        }

        if (balance >= amount) {

            balance = balance - amount;

            System.out.println(name + " Withdraw Successful");

            System.out.println("Remaining Balance = Rs." + balance);

        } else {

            System.out.println(name + " Sorry! Insufficient Balance.");
        }
    }

}
