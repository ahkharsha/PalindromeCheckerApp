# Palindrome Checker App

A console-based Java application designed to validate whether a given string is a palindrome under different conditions, strengthening core programming concepts and data structures.

## Features Implemented

### UC1: Application Entry & Welcome Message
* This is the main starting point for the application.
* It displays a welcome message and the version number when you run it.

### UC2: Hardcoded Palindrome Validation
* Checks if a predefined word is a palindrome using basic logic.
* Prints the result (true/false) to the console.

### UC3: Palindrome Check Using String
* Reverses a word by building a new string backwards.
* Compares it with the original word to check for a match.

### UC4: Character Array-Based Palindrome Check
* Converts the string into a character array to check each letter directly.
* Uses start and end pointers to compare characters without creating new strings.

### UC5: Stack-Based Palindrome Check
* Uses a Stack to store the letters of the word.
* Pops letters off to compare them with the original word in reverse order.

### UC6: Queue + Stack Based Palindrome Check
* Uses a Queue and a Stack together to store the characters.
* Compares letters from the front (Queue) and back (Stack) to see if they match.

### UC7: Deque-Based Optimized Palindrome Checker
* Uses a Deque (Double-Ended Queue) to store the letters.
* Checks if the word is a palindrome by removing letters from both ends at the same time.

### UC8: Linked List Based Palindrome Checker
* Uses a LinkedList to store the letters.
* Compares letters from both ends by removing them until none are left.

### UC9: Recursive Palindrome Checker
* Uses recursion to check for a palindrome.
* Calls itself to compare letters from the outside moving in.

### UC10: Case-Insensitive & Space-Ignored Palindrome
* Ignores spaces, symbols, and letter case to check sentences.
* Cleans up the input before checking if it reads the same forwards and backwards.

### UC11: Object-Oriented Palindrome Service
* Moves the checking logic into a separate helper class called `PalindromeService`.
* Keeps the main file clean and focused only on running the app.

### UC12: Strategy Pattern for Palindrome Algorithms
* Defines a common rule (`PalindromeStrategy`) for all checking methods.
* Allows switching between different ways (like Stack vs Deque) to check for palindromes easily.

### UC13: Performance Comparison
* Measures the time taken (in nanoseconds) for each method to run.
* Helps compare which strategy is faster.

## Tech Stack
* Java

## How to Run (Eclipse IDE)
1. Open the project in Eclipse IDE.
2. Locate `PalindromeCheckerApp.java` in the Package Explorer.
3. Right-click the file, select **Run As**, and click **Java Application**.