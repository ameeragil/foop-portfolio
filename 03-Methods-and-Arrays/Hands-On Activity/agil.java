import java.util.Scanner;

public class agil{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int[] favNum = new int[5];
        
        for(int i = 0; i < 5; i++){
            favNum[i] = input.nextInt();
        }
        System.out.println("Your favorite numbers are:");
        for(int i = 0; i < 5; i++){
            System.out.printf("Number %d: %d%n", i+1, favNum[i]);
        }
    }
}