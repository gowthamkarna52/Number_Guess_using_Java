import java.util.Random;
import java.util.Scanner;

public class Number_Guessing_Game {
    public static void main(String[] args) {
        Random rand=new Random();
        Scanner sc=new Scanner(System.in);
        try{
        int number=rand.nextInt(100)+1;
        int attempts=0;
        int maxAttempts=7;

        System.out.println("Guess the Number (1 to 100)");

        while(attempts<maxAttempts){
            System.out.print("Attempt "+(attempts+1)+": Enter your guess: ");
            try {
                int guess = Integer.parseInt(sc.nextLine());
                attempts++;

                if(guess==number){
                    System.out.println("Correct! You guessed it.");
                    break;
                }
                else if(guess<number){
                    System.out.println("Too low!");
                }
                else{
                    System.out.println("Too high!");
                }
            }
            catch(NumberFormatException e){
                System.out.println("Please enter a valid number.");
            }
        }
        if(attempts==maxAttempts){
            System.out.println("Out of attempts! The number was "+number+".");
        }  
        }
        catch(Exception e){
            System.out.println("An unexpected error occurred: " + e.getMessage());
        } 
        finally{
            sc.close();
            System.out.println("=================== Game over ===================");
        }
    }
}
