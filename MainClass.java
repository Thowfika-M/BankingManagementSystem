import java.util.Scanner;

public class BankManagement {

    static Scanner sc = new Scanner(System.in);
    static BankService bank = new BankService();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Balance Check");
            System.out.println("5. Display All Accounts");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Account ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Initial Deposit: ");
                    double amt = sc.nextDouble();

                    bank.createAccount(id, name, amt);
                    break;

                case 2:
                    System.out.print("Enter Account ID: ");
                    id = sc.nextInt();

                    System.out.print("Enter Amount: ");
                    amt = sc.nextDouble();

                    bank.deposit(id, amt);
                    break;

                case 3:
                    System.out.print("Enter Account ID: ");
                    id = sc.nextInt();

                    System.out.print("Enter Amount: ");
                    amt = sc.nextDouble();

                    bank.withdraw(id, amt);
                    break;

                case 4:
                    System.out.print("Enter Account ID: ");
                    id = sc.nextInt();

                    bank.balanceCheck(id);
                    break;

                case 5:
                    bank.displayAll();
                    break;

                case 6:
                    System.out.println("Thank You!");
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}