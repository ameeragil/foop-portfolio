import java.util.Scanner;

public class agil{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int pass =  0;
        int fail = 0;
        int number = input.nextInt();
        int[] grades = new int[number];
        
        for(int i = 0; i < number; i++){
            grades[i] = input.nextInt();
        }
        for(int i = 0; i < number; i++){
            if (grades[i] >= 75){
                pass++;
            } else {
                fail++;
            }
        }
        System.out.printf("Results:%nPass: %d%nFail: %d", pass, fail);
    }
}