public class Main {

    public static void main(String[] args) {

        ATM atm = new ATM();

        Account account = atm.login();

        if (account != null) {

            atm.showMenu(account);

        } else {

            System.out.println("Access denied.");

        }
    }
}