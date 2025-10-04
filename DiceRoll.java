import java.util.Random;
import java.util.Scanner;

public class DiceRoll {
    public static void main(String[] args){

        //JAVA DICE ROLLING PROGRAM

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int numberOfDice;
        int total=0;

        System.out.print("Enter the # of dice to roll: ");
        numberOfDice = scanner.nextInt();

        if(numberOfDice > 0){
            for(int i=0; i < numberOfDice; i++){
                int roll = random.nextInt(1,7);
                System.out.print("\nYou rolled: " + roll + "\n");
                printDie(roll);
                total +=roll;
            }
            System.out.println("Total: " + total);
        }else{
            System.out.println("# of dice must be greater than 0");
        }

        //DISPLAY ASCII OF DICE
         scanner.close();
    }


    static void printDie(int roll){
        String dice1="""
                 -------
                |       |
                |   0   |
                |       |
                 -------
                """;

        String dice2="""
                 -------
                | 0     |
                |       |
                |     0 |
                 -------
                """;

        String dice3="""
                 -------
                | 0     |
                |   0   |
                |     0 |
                 -------
                """;

        String dice4="""
                 -------
                | 0   0 |
                |       |
                | 0   0 |
                 -------
                """;
    
        String dice5="""
                 -------
                | 0   0 |
                |   0   |
                | 0   0 |
                 -------
                """;
        
        String dice6="""
                 -------
                | 0   0 |
                | 0   0 |
                | 0   0 |
                 -------
                """;
        switch (roll) {
            case 1 -> System.out.println(dice1);
            case 2 -> System.out.println(dice2);
            case 3 -> System.out.println(dice3);
            case 4 -> System.out.println(dice4);
            case 5 -> System.out.println(dice5);
            case 6 -> System.out.println(dice6);
            default -> System.out.println("Invalid roll");
            
        }
    }
}
