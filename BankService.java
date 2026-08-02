import java.util.ArrayList;

public class BankService {

    ArrayList<Account> accounts = new ArrayList<>();

    public void createAccount(int id, String name, double amount) {

        for (Account a : accounts) {
            if (a.accountId == id) {
                System.out.println("Account ID already exists!");
                return;
            }
        }

        accounts.add(new Account(id, name, amount));
        System.out.println("Account Created Successfully.");
    }

    public void deposit(int id, double amt) {
        for (Account a : accounts) {
            if (a.accountId == id) {
                a.balance += amt;
                System.out.println("Deposit Successful.");
                return;
            }
        }
        System.out.println("Account Not Found.");
    }

    public void withdraw(int id, double amt) {
        for (Account a : accounts) {
            if (a.accountId == id) {
                if (amt <= a.balance) {
                    a.balance -= amt;
                    System.out.println("Withdrawal Successful.");
                } else {
                    System.out.println("Insufficient Balance.");
                }
                return;
            }
        }
        System.out.println("Account Not Found.");
    }

    public void balanceCheck(int id) {
        for (Account a : accounts) {
            if (a.accountId == id) {
                System.out.println("Current Balance: " + a.balance);
                return;
            }
        }
        System.out.println("Account Not Found.");
    }

    public void displayAll() {
        if (accounts.isEmpty()) {
            System.out.println("No Accounts Available.");
            return;
        }

        for (Account a : accounts) {
            a.display();
            System.out.println("----------------------");
        }
    }
}