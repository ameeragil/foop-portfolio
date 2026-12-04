import java.util.Scanner;

public class Agil{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        final double PASSING = 75.0;
        final double WW = 0.20;
        final double PT = 0.50;
        final double EX = 0.30;
        System.out.print("Enter your name: ");
        String name = input.nextLine();
        System.out.print("Written Work: ");
        double ww = input.nextDouble();
        System.out.print("Performance Task: ");
        double pt = input.nextDouble();
        
        double gbe = (ww * WW) + (pt * PT);
        double esn = (PASSING - gbe) / EX;
        double hpg = gbe + (100 * EX);
        
        System.out.println();
        System.out.printf("Name: %s%nWritten Work: %.2f%nPerformance Task: %.2f%nGrade Before Exam: %.2f%nExam Score Needed: %.2f%nHighest Possible Grade: %.2f", name, ww, pt, gbe, esn, hpg);
    }
}