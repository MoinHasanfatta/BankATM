package day6practice;

public class BankDemo {

    public static void main(String[] args) {

        Bank bank = new Bank();

        User u1 = new User(bank, "Ali");
        User u2 = new User(bank, "John");
        User u3 = new User(bank, "Sara");
        User u4 = new User(bank, "Rahul");
        User u5 = new User(bank, "Aisha");
        User u6 = new User(bank, "David");
        User u7 = new User(bank, "Neha");

        u1.start();
        u2.start();
        u3.start();
        u4.start();
        u5.start();
        u6.start();
        u7.start();

    }

}