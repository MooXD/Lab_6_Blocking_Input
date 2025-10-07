import java.util.Random;
import java.util.Scanner;

public class HighorLow {
    public static void main(String[] args) {
        Random rand = new Random();
        Scanner in = new Scanner(System.in);
        int numberToGuess = rand.nextInt(10) + 1;
        int userGuess;
        boolean done = false;

        System.out.println("I'm thinking of a number between 1 and 10. Can you guess it?");

        while (!done) {
            System.out.print("Enter your guess: ");

            if (in.hasNextInt()) {
                userGuess = in.nextInt();
            } else {
                System.out.println("That's not a valid number. Please try again.");
                in.next();
                continue;
            }

            if (userGuess > numberToGuess) {
                System.out.println("Your guess was too high. Try again.");
            } else if (userGuess < numberToGuess) {
                System.out.println("Your guess was too low. Try again.");
            } else {
                System.out.println("You got it! The number was " + numberToGuess + ".");
                done = true;
            }
        }

        in.close();
    }
}