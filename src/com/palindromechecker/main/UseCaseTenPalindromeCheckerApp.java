package com.palindromechecker.main;

import java.util.Scanner;

/**
 * UseCaseTenPalindromeCheckerApp
 * Checks if a sentence is a palindrome by ignoring spaces and symbols.
 * It makes everything lowercase and removes special characters before checking.
 * @author Developer
 * @version 10.0
 */
public class UseCaseTenPalindromeCheckerApp {

    /**
     * The main method to run the check.
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        // Preprocess string: remove non-alphanumeric characters and convert to lowercase
        String normalized = input.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        boolean isPalindrome = true;
        
        // Compare characters from both ends
        for (int i = 0; i < normalized.length() / 2; i++) {
            // Compare symmetric characters
            if (normalized.charAt(i) != normalized.charAt(normalized.length() - 1 - i)) {
                isPalindrome = false;
                break;
            }
        }

        System.out.println("Input : " + input);
        System.out.println("Is Palindrome? : " + isPalindrome);
    }
}