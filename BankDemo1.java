package day6practice;

public class BankDemo1 {

    public static void main(String[] args) {

        Bank1 bank = new Bank1();

        String[] users = {
            "Maxi", "Reshma", "Tony", "Ravi",
            "Jeetu", "Danish", "Nitin"
        };

        for (int i = 0; i < users.length; i++) {

            User u = new User(bank, users[i]);
            u.start();
        }
    }

}
