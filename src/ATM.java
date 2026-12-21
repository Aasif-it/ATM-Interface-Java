import java.util.Scanner;

public class ATM {
    private Bank bank;
    private Scanner sc;

    public ATM(){
        bank = new Bank();
        sc=new Scanner(System.in);
    }
    public Account login() {

        for (int i = 1; i <= 3; i++) {

            System.out.print("Enter User ID: ");
            String userId = sc.nextLine();

            System.out.print("Enter PIN: ");
            String pin = sc.nextLine();

            Account account = bank.authenticate(userId, pin);

            if (account != null) {
                System.out.println("Login successful.");
                return account;
            }

            System.out.println("Invalid User ID or PIN.");
        }

        System.out.println("Maximum login attempts reached.");
        return null;
    }
    public void showMenu(Account account) {

        while (true) {

            System.out.println("\n--- ATM MENU ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            String choice = sc.nextLine();

            switch (choice) {

                case "1":
                    System.out.println("Balance: Rs. "
                            + account.getBalance());
                    break;

                case "2":
                    System.out.print("Enter deposit amount: ");
                    double depositAmount = sc.nextDouble();
                    sc.nextLine();
                    account.deposit(depositAmount);
                    break;

                case "3":
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmount = sc.nextDouble();
                    sc.nextLine();
                    account.withdraw(withdrawAmount);
                    break;

                case "4":
                    System.out.print("Enter receiver User ID: ");
                    String receiverId = sc.nextLine();

                    Account receiver = bank.findAccount(receiverId);

                    if (receiver == null) {
                        System.out.println("Account not found.");
                        break;
                    }

                    if (receiver == account) {
                        System.out.println("Cannot transfer to your own account.");
                        break;
                    }

                    System.out.print("Enter transfer amount: ");
                    double transferAmount = sc.nextDouble();
                    sc.nextLine();

                    account.transferTo(receiver, transferAmount);
                    break;

                case "5":
                    account.showHistory();
                    break;

                case "6":
                    System.out.println("Thank you for using ATM.");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
