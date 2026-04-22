import java.util.HashMap;
import java.util.Map;

public class Moneta {

    // Map is used to represent a lookup relationship.
    // Each username is linked to one account.
    private Map<String, Account> accounts;

    public Moneta() {
        this.accounts = new HashMap<>();
    }

    public void createAccount(String name) {
        String key = name.trim().toLowerCase();

        if (accounts.containsKey(key)) {
            throw new DuplicateAccountException("An account with this name already exists.");
        }

        User user = new User(name);
        Account account = new Account(user);
        accounts.put(key, account);

        System.out.println("\nAccount created successfully for " + user.getName() + ".");
    }

    public Account getAccount(String name) {
        String key = name.trim().toLowerCase();

        if (!accounts.containsKey(key)) {
            throw new AccountNotFoundException("Account not found for user: " + name);
        }

        return accounts.get(key);
    }

    public void removeAccount(String name) {
        String key = name.trim().toLowerCase();

        if (!accounts.containsKey(key)) {
            throw new AccountNotFoundException("Cannot remove account. User not found: " + name);
        }

        accounts.remove(key);
        System.out.println("\nAccount removed successfully for " + name + ".");
    }

    public void displayAllAccounts() {
        System.out.println("\n====================================");
        System.out.println("         ALL REGISTERED ACCOUNTS");
        System.out.println("====================================");

        if (accounts.isEmpty()) {
            System.out.println("No accounts registered yet.");
            return;
        }

        for (Account account : accounts.values()) {
            System.out.println("- " + account.getUser().getName());
        }
    }

    public int getAccountCount() {
        return accounts.size();
    }
}