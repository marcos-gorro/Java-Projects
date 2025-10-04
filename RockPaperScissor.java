import java.util.Random;
import java.util.Scanner;

public class RockPaperScissor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();
        String[] choices= {"rock", "paper", "scissors"};
        String playerChoice;
        String computerChoice;
        String playAgain = "yes";

        do{
            System.out.print("\nEnter your move (rock, paper, scissors): ");
            playerChoice = scanner.nextLine().toLowerCase();

            if(!playerChoice.equals("rock") && 
                        !playerChoice.equals("paper") && 
                        !playerChoice.equals("scissors")){
                System.out.println("Invalid choice");
                continue; //skips loop
            }
            
            computerChoice= choices[rand.nextInt(3)];
            System.out.println("Computer chooses " + computerChoice);

            if(computerChoice.equals(playerChoice)){
                System.out.println("It's a tie!");

            }else if(playerWin(playerChoice, computerChoice)){
                System.out.println("You win!");
            }else{
                System.out.println("You lose!");
            }

            System.out.print("Do you want to play again? (Yes/No): ");
            playAgain = scanner.nextLine().toLowerCase();
        } while(playAgain.equals("yes"));

        System.out.println("\nThank you for playing!\n");

        scanner.close();
    }

    static boolean playerWin(String playerChoice, String computerChoice){
        boolean isWon = false;
        switch(playerChoice){
            case "rock" -> {
                            if(computerChoice.equals("scissors")){
                                isWon = true;
                            }
                        }
            case "scissors" -> {
                            if(computerChoice.equals("paper")){
                                isWon = true;
                            }
                        }
            case "paper" -> {
                            if(computerChoice.equals("rock")){
                                isWon = true;
                            }
                        }
        }
        return isWon;
    }
}
