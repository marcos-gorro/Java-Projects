import java.util.Scanner;

public class EnhancedSwitch {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        String day;
        System.out.print("Enter a day of the week: ");
        day = scanner.nextLine();

        switch(day){
            case "Monday", "Tuesday", "Wednesday", "Thursday", "Friday" -> System.out.println("It's a weekday");
            case "Saturday", "Sunday" -> System.out.println("It's weekend");
            default -> System.out.println(day +  " is not a day");
        }

        scanner.close();
    }
}

//switch(variable){
//    case value1, value2 -> statement;
//    case value3 -> statement;
//    default -> statement;
//}
