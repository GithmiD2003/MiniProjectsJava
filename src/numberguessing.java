import java.util.Random;
import java.util.Scanner;

public class numberguessing {
    public static void main(String[] args) {

        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int guess;
        int attempts=0;
        int randNum = random.nextInt(1,11);

        System.out.println("Guess a number between 1 and 10: ");
        System.out.println();

        do{
            System.out.print("Enter guess number: ");
            guess = scanner.nextInt();
            attempts ++;

            if(guess < randNum){
                System.out.println("Too Low!Try again :( ");
            }else if(guess > randNum){
                System.out.println("Too High!Try again :( ");
            }else{
                System.out.println("Guess Correct :) ");
                System.out.printf("%d of Attempts\n",attempts);
            }

        }while(guess != randNum);

        System.out.println("You Won :) ");

        scanner.close();
    }
}
