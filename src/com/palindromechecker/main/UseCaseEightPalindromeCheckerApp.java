package com.palindromechecker.main;

import java.util.LinkedList;
import java.util.Scanner;

/**
 * UseCaseEightPalindromeCheckerApp
 * Checks if a word is a palindrome using a LinkedList.
 * It compares letters from both ends by removing them one by one.
 * @author Developer
 * @version 8.0
 */
public class UseCaseEightPalindromeCheckerApp {

    /**
     * The main method to run the check.
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();
        
        LinkedList<Character> list = new LinkedList<>();
        
        // Add each character to the linked list
        for (char c : input.toCharArray()) {
            list.add(c);
        }
        
        // Flag to track palindrome state
        boolean isPalindrome = true;
        
        // Compare until only one or zero elements remain
        while (list.size() > 1) {
            // Remove elements from both ends: removeFirst() and removeLast()
            if (list.removeFirst() != list.removeLast()) {
                isPalindrome = false;
                break;
            }
        }

        System.out.println("Input : " + input);
        System.out.println("Is Palindrome? : " + isPalindrome);
    }
}