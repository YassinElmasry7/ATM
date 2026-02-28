import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int balance = 50000;
        int password = 0000;
        Scanner Input = new Scanner(System.in);

        System.out.print("Please enter password: ");
        int enteredPassword = Input.nextInt();

        if (enteredPassword != password) {
            System.out.println("Wrong password!");
        } else {
            System.out.println("Login successful!");

            int choice = 0;

            while (choice != 5) {
                System.out.println("\n  Select process  ");
                System.out.println("1. Check Balance");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Transfer");
                System.out.println("5. Exit");
                choice = Input.nextInt();

                switch (choice) {
                    case 1:
                        System.out.println("Your Balance = " + balance);
                        break;

                    case 2:
                        System.out.print("Enter amount to deposit: ");
                        int dAmount = Input.nextInt();
                        if (dAmount > 0) {
                            balance += dAmount;
                            System.out.println("Successful deposit!");
                            System.out.println("Current Balance = " + balance);
                        } else {
                            System.out.println("Invalid amount!");
                        }
                        break;

                    case 3:
                        System.out.print("Enter amount to withdraw: ");
                        int wAmount = Input.nextInt();
                        if (wAmount <= balance && wAmount>0) {
                            balance -= wAmount;
                            System.out.println("Successful withdraw!");
                            System.out.println("Current Balance = " + balance);
                        } else {
                            System.out.println("Insufficient balance!");
                        }
                        break;

                    case 4:
                        String name;
                        System.out.print("Enter receiver name: ");
                        name=Input.next();
                        System.out.print("Enter amount to transfer: ");
                        int tAmount = Input.nextInt();
                        if (tAmount <= balance && tAmount>0) {
                            balance -= tAmount;
                            System.out.println("Successful transfer!");
                            System.out.println("Current Balance = " + balance);
                        } else {
                            System.out.println("Insufficient balance!");
                        }
                        break;

                    case 5:
                        System.out.println("Thanks for using this App!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }
            }
        }
    }
}