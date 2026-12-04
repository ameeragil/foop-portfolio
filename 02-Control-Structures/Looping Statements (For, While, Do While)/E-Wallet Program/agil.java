import java.util.Scanner;

public class agil {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double balance = input.nextDouble();
        int choice = 0;

        while (choice != 4) {
            choice = input.nextInt();

            switch (choice) {
                case 1:
                    double cashInAmount = input.nextDouble();
                    balance += cashInAmount;
                    System.out.printf("Cash In: P%.2f | Balance: P%.2f%n", cashInAmount, balance);
                    break;

                case 2:
                    double payAmount = input.nextDouble();
                    if (balance >= payAmount) {
                        balance -= payAmount;
                        System.out.printf("Payment: P%.2f | Balance: P%.2f%n", payAmount, balance);
                    } else {
                        System.out.println("Payment declined. Not enough balance.");
                    }
                    break;

                case 3:
                    System.out.printf("Balance: P%.2f%n", balance);
                    break;

                case 4:
                    System.out.println("Thank you!");
                    System.out.printf("Final Balance: P%.2f%n", balance);
                    break;

                default:
                    System.out.println("Invalid choice.");
                    break;
            }
        }

    }
}