import java.util.Scanner;

public class Agil{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        final double FARE = 30.0;
        final double FEE = 150.0;
        final double COTTAGE = 1500.0;
        
        String name = input.nextLine();
        int people = input.nextInt();
        int travelMins = input.nextInt();
        double budget = input.nextDouble();
        
        double totalFare = (FARE * people) * 2; // times 2 because they ride going there and coming back
        double totalFee = FEE * people;
        double total = totalFare + totalFee + COTTAGE;
        double costPerPerson = total / people;
        
        int hours = travelMins / 60;
        int mins = travelMins % 60;
        boolean withinBudget = costPerPerson <= budget;
        
        System.out.println("Day Trip to \"Island Garden City of Samal\"");
        System.out.printf("Leader: %s%n", name);
        System.out.printf("Group Size: %d%n", people);
        System.out.printf("%-14s%12s%n", "Item", "Amount (P)");
        System.out.printf("%-14s%12.2f%n", "Boat Fare", totalFare);
        System.out.printf("%-14s%12.2f%n", "Entrance Fee", totalFee);
        System.out.printf("%-14s%12.2f%n", "Cottage", COTTAGE);
        System.out.printf("%-14s%12.2f%n", "Total", total);
        System.out.printf("%-14s%12.2f%n", "Per Person", costPerPerson);
        System.out.printf("Travel Time: %d hr %d min%n", hours, mins);
        System.out.printf("Within Budget: %b", withinBudget);
        
    }
}