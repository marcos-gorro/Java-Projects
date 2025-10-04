import java.util.Scanner;

public class WeightConversionProgram{
    public static void main(String[] args){
        //Weight Conversion Program
        Scanner scanner = new Scanner(System.in);
        
        double weight;;
        double newWeight;
        int choice; 
        
        System.out.println("Weight Conversion Program");
        System.out.println("1. Convert lb to kg");
        System.out.println("2. Convert kg to lb");

        System.out.print("Choice an option: ");
        choice = scanner.nextInt();

    
        if(choice==1){
            System.out.print("Enter weight in lb: ");
            weight = scanner.nextDouble();
            newWeight= weight*0.453592;;
            System.out.printf("Weight in kg is %.2f kg", newWeight);
        }else if (choice==2){
            System.out.print("Enter weight in kg: ");
            weight = scanner.nextDouble();
            newWeight = weight*2.20462;
            System.out.printf("Weight in lb is %.2f kg", newWeight);
        } else{
            System.out.println("Not a valid choice");
        }
        scanner.close();

    }
}