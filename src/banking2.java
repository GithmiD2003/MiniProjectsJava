import java.util.Scanner;

public class banking2 {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        double balance = 0;
        boolean isRunning = true;
        int choice;

        while (isRunning) {
            System.out.println("Welcome to the banking program");
            System.out.println("1. Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.println("**********");
            System.out.print("Enter your choice from 1 to 4: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> showBalance(balance);
                case 2 -> balance += deposit();
                case 3 -> balance = withdraw(balance);
                case 4 -> isRunning = false;
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    static void showBalance(double balance) {
        System.out.println("Your balance is $" + balance);
    }

    static double deposit() {
        System.out.print("Enter amount to deposit: ");
        double amount = scanner.nextDouble();

        if (amount < 0) {
            System.out.println("Invalid amount");
            return 0;
        } else {
            return amount;
        }
    }

    static double withdraw(double balance) {
        System.out.print("Enter amount to withdraw: ");
        double amount = scanner.nextDouble();

        if (amount < 0) {
            System.out.println("Invalid amount");
            return balance;
        } else if (amount > balance) {
            System.out.println("Insufficient balance");
            return balance;
        } else {
            return balance - amount;
        }
    }
}

