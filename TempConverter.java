import java.util.Scanner;

public class TempConverter {
    //using ternary operator
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        double temp;
        double newTemp;
        String unit;

        System.out.println("|Temperature Converter|");

        System.out.print("Enter the temperature: ");
        temp = scanner.nextDouble();
        
        System.out.print("Convert to Celsius or Fahrenheit (C/F): ");
        unit= scanner.next().toUpperCase();

        //ternary operator to determine conversion
        //(condition) ? true : false
        newTemp = (unit.equals("C")) ? (temp - 32 ) * 5 / 9 : (temp * 9 / 5 ) + 32;
        System.out.printf("%.1f°%s",newTemp, unit);


        scanner.close();
    }
}
