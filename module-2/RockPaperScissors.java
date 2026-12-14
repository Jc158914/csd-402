/*
 * Name: Juan Cardenas
 * Date: December 13, 2026
 * Assignment: Module 2.2
 * Description: This program allows the user to play
 * Rock-Paper-Scissors against the computer. It displays
 * both selections and determines the winner.
 * Attribution: Developed with assistance from ChatGPT.
 */

import java.util.Scanner;
import java.util.Random;
import java.util.InputMismatchException;

public class RockPaperScissors {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Random random = new Random();

        // Generate the computer's selection between 1 and 3.
        int computerChoice = random.nextInt(3) + 1;

        // Display the game instructions.
        System.out.println("Welcome to Rock-Paper-Scissors!");
        System.out.println("1 - Rock");
        System.out.println("2 - Paper");
        System.out.println("3 - Scissors");

        try {
            // Prompt the user to enter a selection.
            System.out.print("Enter your choice (1, 2, or 3): ");
            int userChoice = input.nextInt();

            // Validate the user's selection.
            if (userChoice < 1 || userChoice > 3) {
                System.out.println("Invalid selection. Please enter 1, 2, or 3.");
            } else {

                // Display the computer's and user's selections.
                System.out.println("\nComputer selected: "
                        + getChoiceName(computerChoice));

                System.out.println("You selected: "
                        + getChoiceName(userChoice));

                // Display the result of the game.
                System.out.println("Result: "
                        + determineWinner(userChoice, computerChoice));
            }

        } catch (InputMismatchException e) {
            // Handle input that is not an integer.
            System.out.println("Invalid input. Please enter a whole number.");

        } finally {
            // Close the Scanner to release resources.
            input.close();
        }
    }

    // Convert a numeric selection into its corresponding name.
    public static String getChoiceName(int choice) {
        if (choice == 1) {
            return "Rock";
        } else if (choice == 2) {
            return "Paper";
        } else if (choice == 3) {
            return "Scissors";
        } else {
            return "Invalid selection";
        }
    }

    // Compare both selections and determine the winner.
    public static String determineWinner(int userChoice, int computerChoice) {

        if (userChoice == computerChoice) {
            return "It's a tie!";
        } else if ((userChoice == 1 && computerChoice == 3)
                || (userChoice == 2 && computerChoice == 1)
                || (userChoice == 3 && computerChoice == 2)) {
            return "You win!";
        } else {
            return "The computer wins!";
        }
    }
}