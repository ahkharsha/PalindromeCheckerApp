package com.palindromechecker.main;

/**
 * UseCaseFourPalindromeCheckerApp
 * Checks if a word is a palindrome by converting it to a character array.
 * Uses two pointers to compare characters from both ends.
 * @author Developer
 * @version 4.0
 */
public class UseCaseFourPalindromeCheckerApp {

    // The main method to run the check.
    public static void main(String[] args) {
        // Declare and initialize the input string.
        String input = "radar";
        
        // Convert the string into a character array.
        char[] chars = input.toCharArray();
        
        // Initialize pointer at the beginning.
        int start = 0;
        
        // Initialize pointer at the end.
        int end = chars.length - 1;
        
        // Assume palindrome initially.
        boolean isPalindrome = true;
        
        // Continue comparison until pointers cross.
        while (start < end) {
            if (chars[start] != chars[end]) {
                isPalindrome = false;
                break;
            }
            start++;
            end--;
        }

        System.out.println("Input: " + input);
        System.out.println("Is Palindrome? : " + isPalindrome);
    }
}