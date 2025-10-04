import java.util.Scanner;

public class BankProgram {
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {

        //variables
        double balance=0;
        boolean isRunning = true;
        int choice;


        //Display menu
        while(isRunning){
        System.out.println("=======================");
        System.out.println("BANKING PROGRAM");
        System.out.println("=======================");
        System.out.println("1. Show Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
        System.out.println("=======================");

        //Get and process user input
        
        System.out.print("Enter your choice (1-4): ");
        choice = scanner.nextInt();

        switch(choice){
            case 1 -> showBalance(balance);
            case 2 -> balance += deposit();
            case 3 -> balance -= withdraw();
            case 4 -> isRunning = false;  
            default -> System.out.println("Invalid choice. Please try again.");
        }
    }
        scanner.close();
        System.out.println("Thank you for using the banking program. Goodbye!"); 

    }
    static void showBalance(double balance){
            System.out.printf("\nYour current balance is: $%.2f\n", balance);
        }

    static double deposit(){
            double amount;
            System.out.print("Enter amount to deposit: $");
            amount = scanner.nextDouble();

            if(amount > 0){
                System.out.printf("\nSuccessfully deposited $%.2f\n", amount);
                return amount;
            } else {
                System.out.println("Deposit amount must be positive.");
                return 0;
            }
            
    }

    static double withdraw(){
            double amount;
            System.out.print("Enter amount to withdraw: $");
            amount = scanner.nextDouble();

            if(amount > 0){
                System.out.printf("\nSuccessfully withdrew $%.2f\n", amount);
                return amount;
            } else {
                System.out.println("Withdrawal amount must be positive.");
                return 0;
            }   
    }

    
}
