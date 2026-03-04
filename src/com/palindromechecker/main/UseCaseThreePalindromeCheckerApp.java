package com.palindromechecker.main;

/**
 * UseCaseThreePalindromeCheckerApp
 * Checks if a word is a palindrome by reversing it.
 * It builds a new string backwards and compares it to the original.
 * @author Developer
 * @version 3.0
 */
public class UseCaseThreePalindromeCheckerApp {

    // The main method to run the check.
    public static void main(String[] args) {
        String input = "level";
        String reversed = "";

        // Iterate from the last character to the first.
        for (int i = input.length() - 1; i >= 0; i--) {
            reversed += input.charAt(i);
        }

        boolean isPalindrome = input.equals(reversed);

        System.out.println("Original: " + input);
        System.out.println("Reversed: " + reversed);
        System.out.println("Is Palindrome?: " + isPalindrome);
    }
}