import java.util.Scanner;

public class QuizGame {
    public static void main(String[] args) {
        
        //JAVA QUIZ GAME

        String[] questions = {"When is our Anniversary?", 
                             "What did I get you for your 17th birthday?",
                             "Where did we have our first kiss?",
                             "What is the name of the big stuffed animal I have in my room? (We won it at Busch Gardens)",
                             "What did we do at our first date in Barnes and Nobles?",};

        String[][] options = {{"1. January 16", "2. February 15", "3. January 17", "4. January 15"},
                              {"1. Headphones", "2. Pink Water Bottle", "3. Just a Kiss", "4. Mouse "},
                              {"1. Barnes and Nobles", "2. Honda", "3. Nissan", "4. Red Mazda"},
                              {"1. Turtle" , "2. Terry", "3. Squirtle", "4. Lotyl"},
                              {"1. Made Flower Legos", "2. Read Manga", "3. Made Heart Legos", "4. Got Sweet Treats at Starbucks"}};

        Scanner scanner = new Scanner(System.in);
        int[] answers ={4, 2, 3, 3, 1};
        int guess;
        int score=0;
        

        //WELCOME MESSAGE
        System.out.println("------------------------");
        System.out.println("Welcome to the MxR Quiz!");
        System.out.println("------------------------\n");


        for(int i=0; i < questions.length; i++){
            System.out.println(questions[i]);
            for(String option : options[i]){
                System.out.println(option);
            }
            System.out.print("Enter your guess (1-4): ");
            guess = scanner.nextInt();

            if(guess == answers[i]){    
                System.out.println("\n--------");
                System.out.println("Correct!");
                System.out.println("--------\n");
                score++;
            } else{
                System.out.println("\nIncorrect");
                System.out.println("Answer was " + options[i][answers[i]-1].substring(3)+"\n");
            }
        }

        System.out.println("Final Score is " + score + "/5!");

        scanner.close();
    }
}
