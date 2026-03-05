package com.palindromechecker.main;

import com.palindromechecker.service.PalindromeService;

import java.util.Scanner;

/**
 * UseCaseElevenPalindromeCheckerApp
 * Starts the app and uses a separate service to check for palindromes.
 * This keeps the main code clean by moving the logic elsewhere.
 * @author Developer
 * @version 11.0
 */
public class UseCaseElevenPalindromeCheckerApp {

    /**
     * The main method to run the check.
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();
        
        // Instantiate the service
        PalindromeService service = new PalindromeService();
        
        // Call the encapsulated logic
        boolean isPalindrome = service.checkPalindrome(input);

        System.out.println("Input: " + input);
        System.out.println("Is Palindrome: " + isPalindrome);
        scanner.close();
    }
}