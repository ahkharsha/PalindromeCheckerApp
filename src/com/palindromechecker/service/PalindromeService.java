package com.palindromechecker.service;

/**
 * PalindromeService
 * A helper class that actually checks if the word is a palindrome.
 * This keeps the logic separate from the main program.
 * @author Developer
 * @version 1.0
 */
public class PalindromeService {

    /**
     * Checks if the word is a palindrome.
     * @param input The string to check
     * @return true if it is a palindrome, false if not
     */
    public boolean checkPalindrome(String input) {
        int start = 0;
        int end = input.length() - 1;
        
        // Compare characters moving inward
        while (start < end) {
            if (input.charAt(start) != input.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}