package JavaForLoopAssignment;

import java.util.Scanner;

public class NumberGuessingGame {

	public static void main(String[] args) {
		
		System.out.println("Guess a Number between 1 and 10");

        Scanner sc = new Scanner(System.in);

        int randomnumber = (int)(Math.random() * 10) + 1;
        int guess;

        do {
            System.out.print("Your guess: ");
            guess = sc.nextInt();

            if (guess < 1 || guess > 10) {
                System.out.println("Please enter a number between 1 and 10.");
            } else if (guess == randomnumber) {
                System.out.println("Wrong Guess. Try Again!");
            }

        } while (guess != randomnumber);

        System.out.println("🎉 Congratulations! You guessed the correct number: " + randomnumber);
        sc.close();

		
		}
		
	}



