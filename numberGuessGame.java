import java.util.Scanner;
import java.util.Random;

public class numberGuessGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int guess;
        int attempts = 0;
        int min = 1 ;
        int max= 100 ;

        //Welcome message
        System.out.println("Number Guessing Game");

        System.out.print("Choose min #: ");
        min = scanner.nextInt();

        System.out.print("Choose max #: ");
        max = scanner.nextInt();
        int randomNumber= random.nextInt(min , max + 1);

        System.out.printf("Guess a number between %d-%d\n", min, max);
        //Game Loop
        do{
            
            System.out.print("Enter a guess:");
            guess = scanner.nextInt();
            attempts++;

            if (guess== randomNumber){
                System.out.println("CONGRATS! The number was " + randomNumber);
                System.out.println("Number of attempts: "+ attempts);
            }else if(guess < randomNumber){
                System.out.println("TOO LOW! Try again.");
            } else if (guess > randomNumber){
                System.out.println("TOO HIGH! Try again.");
            } else {
                System.out.println("INVALID Guess! Try again.");
            }

        } while (guess != randomNumber);

       
       

        scanner.close();
    }
}
