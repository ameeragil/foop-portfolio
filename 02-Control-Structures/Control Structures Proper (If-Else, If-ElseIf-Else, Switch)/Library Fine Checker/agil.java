import java.util.Scanner;

public class agil{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String borrower = input.nextLine();
        char type = input.next().charAt(0);
        int daysOverdue = input.nextInt();

        double ratePerDay;
        if (type == 'R') {
            ratePerDay = 20.00;
        } else if (type == 'F') {
            ratePerDay = 10.00;
        } else {
            ratePerDay = 5.00;
        }

        double fine = daysOverdue * ratePerDay;

        String borrowingStatus;
        if (fine >= 100.00) {
            borrowingStatus = "Suspended";
        } else {
            borrowingStatus = "Allowed";
        }

        System.out.printf("Borrower: %s Days Overdue: %d Fine: P%.2f Borrowing: %s%n",
                borrower, daysOverdue, fine, borrowingStatus);
    }
}