public class Account {
    int accountId;
    String name;
    double balance;

    public Account(int accountId, String name, double balance) {
        this.accountId = accountId;
        this.name = name;
        this.balance = balance;
    }

    public void display() {
        System.out.println("ID: " + accountId);
        System.out.println("Name: " + name);
        System.out.println("Balance: " + balance);
    }
}