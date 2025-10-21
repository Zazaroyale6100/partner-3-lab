import java.util.Random;
import java.util.Scanner;

public class GameCollection {

    /**
     * Implements a Guessing Game where the user tries to guess a random number within a range.
     * The user has a predefined number of tries.
     */
    public static void guessingGame() {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        boolean playAgain = true;

        while (playAgain) {
            int min = 1;
            int max = 100;
            int maxTries = 5;
            int randomNumber = random.nextInt(max - min + 1) + min;
            int triesLeft = maxTries;
            boolean guessedCorrectly = false;

            System.out.printf("I'm thinking of a number between %d and %d. \n", min, max);
            System.out.printf("Guess what it is. You have %d tries: ", maxTries);

            while (triesLeft > 0 && !guessedCorrectly) {
                try {
                    int guess = scanner.nextInt();
                    if (guess < min || guess > max) {
                        System.out.printf("Please guess a number between %d and %d. ( %d tries left): ", min, max, triesLeft);
                        continue;
                    }

                    if (guess == randomNumber) {
                        System.out.println("You got it!");
                        guessedCorrectly = true;
                    } else if (guess < randomNumber) {
                        triesLeft--;
                        if (triesLeft > 0) {
                            System.out.printf("Nope! Too low. Try again (%d tries left): ", triesLeft);
                        }
                    } else { // guess > randomNumber
                        triesLeft--;
                        if (triesLeft > 0) {
                            System.out.printf("Nope! Too high. Try again (%d tries left): ", triesLeft);
                        }
                    }
                } catch (java.util.InputMismatchException e) {
                    System.out.printf("Invalid input. Please enter a number. (%d tries left): ", triesLeft);
                    scanner.next(); // Consume the invalid input
                }
            }

            if (!guessedCorrectly) {
                System.out.printf("Nope! You lost. The number was %d\n", randomNumber);
            }

            System.out.print("Do you want to play again? (Y/N): ");
            String response = scanner.next().trim().toUpperCase();
            playAgain = response.equals("Y");
        }
    }

    /**
     * Implements a Rock-Paper-Scissors game against the computer.
     */
    public static void rockPaperScissors() {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        boolean playAgain = true;

        while (playAgain) {
            System.out.print("Do you want to play? (Y/N): ");
            String initialResponse = scanner.next().trim().toUpperCase();
            if (!initialResponse.equals("Y")) {
                playAgain = false;
                continue;
            }

            System.out.print("Enter your choice: 1. paper, 2. scissors, 3. rock: ");
            try {
                int playerChoice = scanner.nextInt();
                if (playerChoice < 1 || playerChoice > 3) {
                    System.out.println("Invalid choice. Please choose 1, 2, or 3.");
                    continue;
                }

                int computerChoice = random.nextInt(3) + 1; // 1: paper, 2: scissors, 3: rock

                String[] choices = {"Paper", "Scissors", "Rock"};
                System.out.printf("You chose: %s, Computer chose: %s\n", choices[playerChoice - 1], choices[computerChoice - 1]);

                if (playerChoice == computerChoice) {
                    System.out.println("It is a tie!");
                } else if ((playerChoice == 1 && computerChoice == 3) || // Paper beats Rock
                           (playerChoice == 2 && computerChoice == 1) || // Scissors beats Paper
                           (playerChoice == 3 && computerChoice == 2)) { // Rock beats Scissors
                    System.out.println("You win!");
                } else {
                    System.out.println("Computer wins!");
                }

            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number (1, 2, or 3).");
                scanner.next(); // Consume the invalid input
            }
        }
    }

    /**
     * Displays a menu for selecting games.
     */
    public static void displayMenu() {
        System.out.println("\n--- Game Menu ---");
        System.out.println("1. Play Guessing Game");
        System.out.println("2. Play Rock-Paper-Scissors");
        System.out.println("3. Exit");
        System.out.print("Enter your choice: ");
    }

    public static void main(String[] args) {
        Scanner mainScanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            displayMenu();
            try {
                int choice = mainScanner.nextInt();
                switch (choice) {
                    case 1:
                        guessingGame();
                        break;
                    case 2:
                        rockPaperScissors();
                        break;
                    case 3:
                        running = false;
                        System.out.println("Exiting game program. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please enter 1, 2, or 3.");
                }
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                mainScanner.next(); // Consume the invalid input
            }
        }
        mainScanner.close();
    }
}

