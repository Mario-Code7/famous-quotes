package com.pluralsight;

import java.util.Random;
import java.util.Scanner;

public class FamousQuotes {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);
        Random random = new Random();

        String[] quotes = {"The only way to do great work is to love what you do. – Steve Jobs",
                "In the middle of difficulty lies opportunity. – Albert Einstein",
                "Success is not final, failure is not fatal: It is the courage to continue that counts. – Winston Churchill",
                "Believe you can and you're halfway there. – Theodore Roosevelt",
                "You miss 100% of the shots you don’t take. – Wayne Gretzky",
                "The future belongs to those who prepare for it today. – Malcolm X",
                "Happiness is not something ready made. It comes from your own actions. – Dalai Lama",
                "Do not go where the path may lead, go instead where there is no path and leave a trail. – Ralph Waldo Emerson",
                "It always seems impossible until it’s done. – Nelson Mandela",
                "Be yourself; everyone else is already taken. – Oscar Wilde"};

        boolean anotherSaying = true;


        while (anotherSaying) {
            System.out.println("=== Famous Quotes ===");
            System.out.println("(A) to select another quit: ");
            System.out.println("(R) to select a random quote: ");
            System.out.println("(Q) to quit the application: ");
            System.out.println("Your choice: ");

            String userInput = myScanner.nextLine().trim();

            switch (userInput.toUpperCase()) {
                case "Q":
                    anotherSaying = false;
                    System.out.println("Sorry....Goodbye!");
                    break;
                case "R":
                    int randomI = random.nextInt(quotes.length);
                    System.out.println("\n" + quotes[randomI]);
                    break;
                case "1":
                case "2":
                case "3":
                case "4":
                case "5":
                case "6":
                case "7":
                case "8":
                case "9":
                case "10":


            }
        }

    }
}
