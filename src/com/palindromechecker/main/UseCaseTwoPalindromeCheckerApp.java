package com.palindromechecker.main;

/**
 * RunPalindromeChecker
 * Checks if a specific word is a palindrome.
 * It compares characters from the start and end to see if they match.
 * @author Developer
 * @version 2.0
 */
public class UseCaseTwoPalindromeCheckerApp {

    /**
     * The main method to run the check.
     */
    public static void main(String[] args) {
        // Welcome Message
        System.out.println("Welcome to the Palindrome Checker Management System");
        System.out.println("System initialized successfully.\n");

        // Hardcoded Palindrome Validation
        String input = "madam";
        boolean isPalindrome = true;
        
        int start = 0;
        int end = input.length() - 1;

        // Compare characters from both ends
        while (start < end) {
            if (input.charAt(start) != input.charAt(end)) {
                isPalindrome = false;
                break;
            }
            start++;
            end--;
        }

        // Display the result
        System.out.println("Input text: " + input);
        System.out.println("Is it a Palindrome?: " + isPalindrome);
    }
}