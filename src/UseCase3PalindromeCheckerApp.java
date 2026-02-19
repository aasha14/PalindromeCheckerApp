/**
 *
 *MAIN CLASS UseCase2PalindromeCheckerApp
 *Use Case 2: Hardcoded Palindrome Validation
 *Description:
 *This class demonstrates basic palindrome validation.
 *using a hardcoded string value.
 *At this stage, the application:
 *Stores a predefined string
 *Compares characters from both ends
 * Determines whether the string is a palindrome
 *
 *Displays the result on the console
 *This use case introduces fundamental comparison logic
 *before using advanced data structures.
 *@author Aasha Kumari
 *@version 2.0
        */

import java.util.Scanner;

public class UseCase3PalindromeCheckerApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a word to check if it is a palindrome:");
        String word = scanner.nextLine();

        // Convert to lowercase to ignore case sensitivity
        word = word.toLowerCase();

        boolean isPalindrome = true;
        int left = 0;
        int right = word.length() - 1;

        while (left < right) {
            if (word.charAt(left) != word.charAt(right)) {
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }

        if (isPalindrome) {
            System.out.println("Result: \"" + word + "\" is a palindrome.");
        } else {
            System.out.println("Result: \"" + word + "\" is NOT a palindrome.");
        }

        scanner.close();
    }
}

