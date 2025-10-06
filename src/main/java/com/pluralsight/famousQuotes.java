package com.pluralsight;

import java.util.Scanner;

public class famousQuotes {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);

        // Step 1: Create an array of 10 quotes
        String[] quotes = {
                "The best way to get started is to quit talking and begin doing. – Walt Disney",
                "Don’t let yesterday take up too much of today. – Will Rogers",
                "It’s not whether you get knocked down, it’s whether you get up. – Vince Lombardi",
                "If you can dream it, you can do it. – Walt Disney",
                "Success is not in what you have, but who you are. – Bo Bennett",
                "Act as if what you do makes a difference. It does. – William James",
                "Never bend your head. Always hold it high. – Helen Keller",
                "What you get by achieving your goals is not as important as what you become. – Zig Ziglar",
                "You are never too old to set another goal or to dream a new dream. – C.S. Lewis",
                "Believe you can and you're halfway there. – Theodore Roosevelt"
        };

        boolean keepGoing = true;

        // Step 2: Loop until user wants to stop
        while (keepGoing) {
            try {
                // Prompt user
                System.out.print("Enter a number between 1 and 10 to see a quote: ");
                int choice = scn.nextInt();

                // Display selected quote
                System.out.println("\n" + quotes[choice - 1]);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("\nThat number doesn’t exist! Please choose between 1 and 10.\n");
            } catch (Exception e) {
                System.out.println("\nInvalid input! Please enter a number.\n");
                scn.nextLine(); // clear invalid input
            }

            // Ask if they want to see another
            System.out.print("Would you like to see another quote? (yes/no): ");
            String answer = scn.next().toLowerCase();

            if (!answer.equals("yes")) {
                keepGoing = false;
                System.out.println("Goodbye!");
            }
        }
    }
}