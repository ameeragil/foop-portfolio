import java.util.Scanner;

public class Agil{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        final double PRICE = 285.0;
        final int PACK = 5;
        
        int shirts = input.nextInt();
        input.nextLine();
        String name = input.nextLine();
        String size = input.nextLine();
        double paid = input.nextDouble();
        
        char sizeLetter = size.charAt(0);
        int packs = shirts / PACK;
        int loose = shirts % PACK;
        double totalCost = shirts * PRICE;
        double balance = totalCost - paid;
        int percentPaid = (int) ((paid / totalCost) * 100);
        boolean fullyPaid = paid >= totalCost;
        
        System.out.printf("Buyer : %s%nSize: %c%nShirts: %d%nPacks of 5: %d%nLoose Shirts: %d%nTotal Cost: P%.2f%nAmount Paid: P%.2f%nBalance: P%.2f%nPercent Paid: %d%%%nFully Paid: %b", name, sizeLetter, shirts, packs, loose, totalCost, paid, balance, percentPaid, fullyPaid);
    }
}