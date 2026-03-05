package com.palindromechecker.main;

import java.util.Scanner;

/**
 * UseCaseNinePalindromeCheckerApp
 * Checks if a word is a palindrome using recursion.
 * It calls itself to compare the first and last letters, moving inward.
 * @author Developer
 * @version 9.0
 */
public class UseCaseNinePalindromeCheckerApp {

    /**
     * The main method to run the check.
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string to check: ");
        String input = scanner.nextLine(); // Taking input dynamically

        // Call the recursive method starting at the first and last index
        boolean isPalindrome = check(input, 0, input.length() - 1);

        System.out.println("Input : " + input);
        System.out.println("Is Palindrome? : " + isPalindrome);
        
        scanner.close();
    }

    /**
     * Recursively checks if the string is a palindrome.
     * @param s     Input string
     * @param start Starting index
     * @param end   Ending index
     * @return true if palindrome, otherwise false
     */
    private static boolean check(String s, int start, int end) {
        // Base condition: If pointers cross or meet, all characters matched
        if (start >= end) {
            return true;
        }
        // Base condition: Mismatch found
        if (s.charAt(start) != s.charAt(end)) {
            return false;
        }
        // Recursive call moving pointers inward
        return check(s, start + 1, end - 1);
    }
}