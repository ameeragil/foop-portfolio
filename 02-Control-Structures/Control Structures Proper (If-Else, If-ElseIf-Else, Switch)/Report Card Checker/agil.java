import java.util.Scanner;

public class agil {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String name = input.nextLine();
        int q1 = input.nextInt();
        int q2 = input.nextInt();
        int q3 = input.nextInt();
        int q4 = input.nextInt();

        double average = (q1 + q2 + q3 + q4) / 4.0;

        String descriptor;
        String remarks;
        String honor;
        
        if (average >= 90) {
            descriptor = "Outstanding";
        } else if (average >= 85) {
            descriptor = "Very Satisfactory";
        } else if (average >= 80) {
            descriptor = "Satisfactory";
        } else if (average >= 75) {
            descriptor = "Fairly Satisfactory";
        } else {
            descriptor = "Did Not Meet Expectations";
        }

        
        if (average >= 75) {
            remarks = "Passed";
        } else {
            remarks = "Failed";
        }

        
        if (average >= 98) {
            honor = "With Highest Honors";
        } else if (average >= 95) {
            honor = "With High Honors";
        } else if (average >= 90) {
            honor = "With Honors";
        } else {
            honor = "None";
        }

        System.out.printf("Name: %s%n", name);
        System.out.printf("Average: %.2f%n", average);
        System.out.printf("Descriptor: %s%n", descriptor);
        System.out.printf("Remarks: %s%n", remarks);
        System.out.printf("Honor: %s%n", honor);
    }
}