import java.util.Scanner;
import java.nio.channels.Pipe.SourceChannel;
import java.util.Random;

public class SlotMachine {
    static Scanner scan = new Scanner(System.in);
    public static void main(String[] args) {
        
        // JAVA SLOT MACHINE


        //DECLARE VAR
        Scanner scanner= new Scanner(System.in);
        int balance = 100;
        int bet;
        int payout;
        String[] row;
        Boolean hasWon= false;
        String playAgain;
        int check;
        

        System.out.println("\n/''''''''''''''''''''''''''''\\");
        System.out.println("     Welcome to the Slots!    ");
        System.out.println("  Symbols: .^. (_) <{} /_\\ * " );
        System.out.println("\\____________________________/");
        System.out.println("1. Place Bet");
        System.out.println("2. Jackpot Info");
        System.out.print("Choose an Option: ");
        check = scanner.nextInt();

        if (check == 2){
            prinkJackpotInfo();
        } 
            while(balance > 0){
                System.out.println("Current Balance: $" + balance);
                System.out.print("Place your bet amount: $");
                bet = scanner.nextInt();
                scanner.nextLine();

                if(bet > balance){
                    System.out.println("\nINSUFFICENT FUNDS\n");
                    continue;
                } else if(bet<=0){
                    System.out.println("\nBet must be greater than 0\n");
                    continue;
                }else{
                    balance-=bet;
                }
                

                System.out.println("Spinning...");
                row = spinRow();
                printRow(row);
                payout = getPayout(row, bet);
                if(payout > 0 && hasWon){
                    System.out.println("You Won a Continuous Jackpot (Double Winnings) of $"+ payout*2 +"!!!!\n");
                }else if(payout>0){
                    System.out.println("You won $" + payout + "!!!\n");
                    balance+=payout;
                    hasWon = true;
                }else {
                    System.out.println("Sorry you didn't win anything :(\n");
                    hasWon=false;
                }
                
                System.out.print("Do you want to Continue? (Y/N): ");
                playAgain= scanner.nextLine().toUpperCase();

                if(!playAgain.equals("Y")){
                    break;
                }
        
        }   
        if (balance > 0){
        System.out.println("\nThank you for Playing!");
        System.out.println("Your Balance Remaining is $" + balance+ "\n");
        } else {
            System.out.println("Sorry you don't have any funds left to play :(\n");
        }
        scanner.close();
    }

    static String[] spinRow(){

        String[] symbols= {".^.", "(_)", "<{}", "/_\\", " * "};
        String[] row = new String[3];
        Random random = new Random();
        for(int i=0; i<3; i++){
            row[i] = symbols[random.nextInt(symbols.length)];
        }
        
        return row;
    }
    static void printRow(String[] row){
        System.out.println("\n|-----------------|");
        System.out.println("| " + String.join(" | ", row) + " |");
        System.out.println("|-----------------|\n");

    }
    static int getPayout(String[] row, int bet){
        
        if(row[0].equals(row[1]) && row[1].equals(row[2])){
            return switch(row[0]){
                case ".^." -> bet*3;
                case "(_)" -> bet*4;
                case "<{}" -> bet*5;
                case "/_\\" -> bet* 10;
                case " * " -> bet * 20;
                default -> 0;
            };
        }else if (row[0].equals(row[1])){
            return switch(row[0]){
                case ".^." -> bet;
                case "(_)" -> bet + bet/2;
                case "<{}" -> bet*2;
                case "/_\\" -> bet*2 +bet/2;
                case " * " -> bet * 5;
                default -> 0;
            };
        }else if (row[1].equals(row[2])){
            return switch(row[1]){
                case ".^." -> bet;
                case "(_)" -> bet + bet/2;
                case "<{}" -> bet*2;
                case "/_\\" -> bet*2 +bet/2;
                case " * " -> bet * 5;
                default -> 0;
            };
        
        } else{
            return 0;
        }
    }
    static void prinkJackpotInfo(){
        String ex3Row = (" .^. | .^. | .^. ");
        String ex2Pair = (" .^. | .^. | <{} ");
        int choice;

        System.out.println("\n/'''''''''''''''''\\");
        System.out.println("    Jackpot Info     ");
        System.out.println("\\_________________/");
        System.out.println("1. Three in a Row");
        System.out.println("2. Pairs Side by Side");
        System.out.println("3. Continuous Jackpot");
        System.out.println("4. Symbol Winnings");
        System.out.println("5. Return to Betting");
        System.out.print("\nChoose an Option (1-5): ");
        choice= scan.nextInt();

        switch(choice){
            case 1 -> {System.out.println("\n        |Three in a Row|");
                        System.out.println("When three of same symbols appear\n");
                        System.out.println("Example Jackpot");
                        System.out.println(ex3Row);
                        System.out.println("\n1. Go Back");
                        System.out.println("2. Quit");
                        System.out.print("Choose an Option (1-2): ");
                        choice = scan.nextInt();
                      }
            case 2 -> {System.out.println("\n        |Pairs Side by Side|");
                        System.out.println("When same symbol appears on either side\n");
                        System.out.println("Example Jackpot");
                        System.out.println(ex2Pair);
                        System.out.println("\n1. Go Back");
                        System.out.println("2. Quit");
                        System.out.print("Choose an Option (1-2): ");
                        choice = scan.nextInt();
                        }
            case 3 -> { System.out.println("\n            |Continuous Jackpot|");
                        System.out.println("Doubles payout if you had won in the previous round\n(Three in a Row or Pars Side by Side)");
                        System.out.println("\n1. Go Back");
                        System.out.println("2. Quit");
                        System.out.print("Choose an Option (1-2): ");
                        choice = scan.nextInt();
                        }
            case 4 -> { System.out.println("\n|Symbol Winnings|\n");
                        System.out.println("|Three in a Row|");
                        System.out.println(".^. = 3x of bet");
                        System.out.println("(_) = 4x of bet");
                        System.out.println("<{} = 5x of bet");
                        System.out.println("/_\\ = 10x of bet");
                        System.out.println(" *  = 20x of bet\n");
                        System.out.println("|Pairs Side by Side|");
                        System.out.println(".^. = 1x of bet");
                        System.out.println("(_) = 1.5x of bet");
                        System.out.println("<{} = 2x of bet");
                        System.out.println("/_\\ = 2.5x of bet");
                        System.out.println(" *  = 5x of bet");
                        System.out.println("\n1. Go Back");
                        System.out.println("2. Quit");
                        System.out.print("Choose an Option (1-2): ");
                        choice = scan.nextInt();
            }
            case 5 -> System.out.println("\nReturning to Betting\n");
            default -> System.out.println("\nReturning to Betting\n");
        }
        
        if (choice == 1){
            prinkJackpotInfo();
        } else{
            System.out.println("\nReturning to Betting\n");
        }
        

    }
}   
