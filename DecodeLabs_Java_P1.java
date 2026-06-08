import java.util.Random;
import java.util.Scanner;

public class DecodeLabs_Java_P1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        char playAgain;
        int totalScore = 0;

        System.out.println("===== NUMBER GUESSING GAME =====");

        do {
            int secretNumber = random.nextInt(100) + 1;
            int maxAttempts = 10;
            int attempts = 0;
            int score = 0;
            boolean guessedCorrectly = false;

            System.out.println("\nI have selected a number between 1 and 100.");
            System.out.println("You have " + maxAttempts + " attempts to guess it.");

            while (attempts < maxAttempts) {

                try {
                    System.out.print("Enter your guess: ");
                    int guess = Integer.parseInt(sc.nextLine());

                    if (guess <= 0) {
                        System.out.println("Please enter a positive number.");
                        continue;
                    }

                    attempts++;

                    if (guess > secretNumber) {
                        System.out.println("The number you entered is Too high!");
                    } 
                    else if (guess < secretNumber) {
                        System.out.println("The number you entered is Too low!");
                    } 
                    else {
                        guessedCorrectly = true;

                        if (attempts <= 3) {
                            score = 100;
                        } else if (attempts <= 6) {
                            score = 70;
                        } else {
                            score = 50;
                        }

                        totalScore += score;

                        System.out.println("\nCongratulations!");
                        System.out.println("You guessed the number: " + secretNumber);
                        System.out.println("Attempts used: " + attempts);
                        System.out.println("Score of this round: " + score);
                        break;
                    }

                    System.out.println("Attempts left: "
                            + (maxAttempts - attempts));

                } catch (NumberFormatException e) {
                    System.out.println("Invalid input! Please enter a valid number.");
                }
            }

            if (!guessedCorrectly) {
                System.out.println("\nGame Over!");
                System.out.println("You have used all " + maxAttempts + " attempts.");
                System.out.println("The correct number was: " + secretNumber);
                System.out.println("Score this round: 0");
            }

            System.out.println("Total Score: " + totalScore);

           while (true) {
    System.out.print("\nEnter Y to play another round or N to quit: ");
    String choice = sc.nextLine().trim().toUpperCase();

    if (choice.equals("Y")) {
        playAgain = 'Y';
        break;
    } 
    else if (choice.equals("N")) {
        playAgain = 'N';
        break;
    } 
    else {
        System.out.println("Invalid choice! Please enter Y or N only.");
    }
}

} while (playAgain == 'Y');

System.out.println("\n===== GAME SUMMARY =====");
System.out.println("Final Score: " + totalScore);
System.out.println("Thank you for playing the Number Guessing Game!");
System.out.println("Goodbye!");

sc.close();
    }
}