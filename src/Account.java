import java.util.ArrayList;

public class Account {
    private String userId;
    private String pin;
    private double balance;
    private ArrayList<Transaction> transactions;

    public Account(String userId, String pin, double balance) {
        this.userId = userId;
        this.pin = pin;
        this.balance = balance;
        this.transactions = new ArrayList<>();
    }

    public String getUserId() {
        return userId;
    }
    public boolean verifyPin(String inputPin){
        return pin.equals(inputPin);
    }

    public double getBalance() {
        return balance;
    }

    //deposit
    public void deposit(double amount){
        if(amount<=0 ||!Double.isFinite(amount)){
            System.out.println("invalid input ");
            return;
        }
        balance = balance + amount;
        transactions.add(new Transaction("Deposit",amount));
        System.out.println("Deposit Successfully");
        System.out.println("Balance Rs." + balance);

    }
    // withdraw
    public void withdraw(double amount){
        if(amount<=0 ||!Double.isFinite(amount)){
            System.out.println("invalid amount");
            return;
        }
        if(amount>balance){
            System.out.println("insufficiant balance ");
            return;
        }
        balance = balance - amount;
        transactions.add(new Transaction("withdraw",amount));
        System.out.println("withdraw Successfully");
        System.out.println("Balance Rs." + balance);
    }
    //transfer

    public void transferTo(Account receiver, double amount){
        if(amount<=0 ||!Double.isFinite(amount)){
            System.out.println("invalid amount");
            return;
        }
        if(amount>balance){
            System.out.println("insufficiant balance ");
            return;
        }
        balance = balance - amount;
        receiver.deposit(amount);
        transactions.add(new Transaction("transfer",amount));
        System.out.println("transfer Successfully");
        System.out.println("Balance Rs." + balance);

    }

    // history
    public void showHistory(){
        if (transactions.isEmpty()){
            System.out.println("No History Found");
            return;
        }
        System.out.println("Transaction History");
        for(Transaction t : transactions){
            System.out.println(t);
        }
    }

}
