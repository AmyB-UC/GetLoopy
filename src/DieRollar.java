import java.util.Scanner;
import java.util.Random;

public class DieRollar {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        Random rand = new Random();

        // Declare variables for die values, roll count, sum and play again
        int die1, die2, die3, sum, rollCount;
        String playAgain = "";

        // Outer do while loop to keep playing until the user quits
        do {
            // Reset roll count for each game
            rollCount = 0;

            // Print the table header
            System.out.printf("%-10s %-10s %-10s %-10s %-10s%n", "Roll", "Die1", "Die2", "Die3", "Sum");
            System.out.println("----------------------------------------------------------");

            // Loop until we get a triple
            do {
                // Generate 3 random die values 1-6
                die1 = rand.nextInt(6) + 1;
                die2 = rand.nextInt(6) + 1;
                die3 = rand.nextInt(6) + 1;

                // Calculate the sum
                sum = die1 + die2 + die3;

                // Increment roll count
                rollCount++;

                // Print the row
                System.out.printf("%-10d %-10d %-10d %-10d %-10d%n", rollCount, die1, die2, die3, sum);

            } while (die1 != die2 || die2 != die3); // repeat until triple

            // Display the winning triple
            System.out.println("----------------------------------------------------------");
            System.out.println("Triple! All three dice rolled " + die1 + " after " + rollCount + " rolls!");

            // Prompt the user to play again
            System.out.print("Play again? (Y/N): ");
            playAgain = in.nextLine();

        } while (playAgain.equalsIgnoreCase("Y")); // repeat if user wants to play again

        System.out.println("Thanks for playing!");
    }
}