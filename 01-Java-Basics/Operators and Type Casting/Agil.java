public class Agil{
    public static void main(String[] args){
        int totalSeconds = 4000;
        int hours = totalSeconds / 3600;
        int minutes = (totalSeconds % 3600) / 60;
        int seconds = totalSeconds % 60;
        System.out.println("4000 seconds = " + hours + " hr " + minutes + " min " + seconds + " sec");
        
        int score1 = 85;
        int score2 = 90;
        int score3 = 78;
        double average = (double)(score1 + score2 + score3) / 3;
        System.out.println("Average of 85, 90, 78 = " + average);
        
        System.out.println("Is 4000 even? " + (totalSeconds % 2 == 0));
    }
}