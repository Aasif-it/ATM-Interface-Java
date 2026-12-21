import java.util.HashMap;

public class Bank {
    private HashMap<String,Account> accounts;
    public Bank(){
        accounts = new HashMap<>();
        addAccount(new Account("1001","1234",10000));
        addAccount(new Account("1002","5678",15000));
    }
    public void addAccount(Account account){
        accounts.put(account.getUserId(),account);
    }
    public Account findAccount(String userId){
        return accounts.get(userId);
    }
    public Account authenticate(String userId,String pin){
        Account account = findAccount(userId);
        if (account != null && account.verifyPin(pin)) {

            return account;
        }
        return null;

    }
}
