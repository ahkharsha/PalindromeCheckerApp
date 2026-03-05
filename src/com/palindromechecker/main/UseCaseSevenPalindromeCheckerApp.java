package com.palindromechecker.main;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

/**
 * UseCaseSevenPalindromeCheckerApp
 * Checks if a word is a palindrome using a Deque.
 * It compares letters from both ends by removing them one by one.
 * @author Developer
 * @version 7.0
 */
public class UseCaseSevenPalindromeCheckerApp {

    /**
     * The main method to run the check.
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();
        
        // Create a Deque to store characters
        Deque<Character> deque = new ArrayDeque<>();
        
        // Add each character to the deque
        for (char c : input.toCharArray()) {
            deque.addLast(c);
        }
        
        // Flag to track palindrome result
        boolean isPalindrome = true;
        
        // Continue comparison while more than one element exists
        while (deque.size() > 1) {
            // Remove from both ends and compare
            if (deque.removeFirst() != deque.removeLast()) {
                isPalindrome = false;
                break;
            }
        }

        System.out.println("Input : " + input);        
        System.out.println("Is Palindrome? : " + isPalindrome);
    }
}