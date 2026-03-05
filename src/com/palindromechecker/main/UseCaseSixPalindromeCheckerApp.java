package com.palindromechecker.main;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

/**
 * UseCaseSixPalindromeCheckerApp
 * Checks if a word is a palindrome using both a Queue and a Stack.
 * It compares letters from the start (Queue) and end (Stack) at the same time.
 * @author Developer
 * @version 6.0
 */
public class UseCaseSixPalindromeCheckerApp {

    /**
     * The main method to run the check.
     */
    public static void main(String[] args) {
        String input = "racecar"; 
        
        // Create a Queue to store characters in FIFO order
        Queue<Character> queue = new LinkedList<>(); 
        
        // Create a Stack to store characters in LIFO order
        Stack<Character> stack = new Stack<>(); // [cite: 341]
        
        // Insert each character into both queu
        
        // Insert each character into both queue and stack
        for (char c : input.toCharArray()) {
            queue.add(c);
            stack.push(c);
        }
        
        // Flag to track palindrome status
        boolean isPalindrome = true;
        
        // Compare characters until the queue becomes empty
        while (!queue.isEmpty()) {
            // Compare dequeue vs pop
            if (queue.poll() != stack.pop()) { 
                isPalindrome = false;
                break;
            }
        }

        System.out.println("Input : " + input);
        System.out.println("Is Palindrome? : " + isPalindrome);
    }
}