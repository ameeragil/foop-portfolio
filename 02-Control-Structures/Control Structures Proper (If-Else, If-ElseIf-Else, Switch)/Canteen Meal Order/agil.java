import java.util.Scanner;

public class agil{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int mealNumber = input.nextInt();
        int quantity = input.nextInt();

        String meal = "";
        double price = 0;

        switch (mealNumber) {
            case 1:
                meal = "Chicken Adobo with Rice";
                price = 65.00;
                break;
            case 2:
                meal = "Pork Sinigang with Rice";
                price = 75.00;
                break;
            case 3:
                meal = "Pancit Canton";
                price = 45.00;
                break;
            case 4:
                meal = "Tortang Talong with Rice";
                price = 55.00;
                break;
            default:
                price = 0;
                break;
        }

        if (mealNumber < 1 || mealNumber > 4) {
            System.out.println("Invalid meal number");
        } else {
            double total = price * quantity;
            System.out.printf("Meal: %s Price: P%.2f Quantity: %d Total: P%.2f%n",
                    meal, price, quantity, total);
        }

    }
}