package com.palindromechecker.main;

import java.util.Stack;

/**
 * UseCaseFivePalindromeCheckerApp
 * Checks if a word is a palindrome using a Stack.
 * It pushes letters onto a stack and pops them off to reverse the order.
 * @author Developer
 * @version 5.0
 */
public class UseCaseFivePalindromeCheckerApp {

    /**
     * The main method to run the check.
     */
    public static void main(String[] args) {
        // Declare and initialize the input string.
        String input = "noon";
        
        // Create a Stack to store characters.
        Stack<Character> stack = new Stack<>();
        
        // Push each character of the string into the stack.
        for (char c : input.toCharArray()) {
            stack.push(c);
        }
        
        // Assume palindrome initially.
        boolean isPalindrome = true;
        
        // Iterate again through original string and compare with popped characters.
        for (char c : input.toCharArray()) {
            if (c != stack.pop()) {
                isPalindrome = false;
                break;
            }
        }

        System.out.println("Input : " + input);
        System.out.println("Is Palindrome? : " + isPalindrome);
    }
}