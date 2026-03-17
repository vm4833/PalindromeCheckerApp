import java.util.Deque;
import java.util.LinkedList;
import java.util.Scanner;

public class UC7PalindromeCheckerApp {

    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println("   UC7: Deque-Based Palindrome Checker");
        System.out.println("=================================");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string to check for palindrome: ");
        String input = scanner.nextLine();

        if (isPalindrome(input)) {
            System.out.println("The string \"" + input + "\" is a palindrome.");
        } else {
            System.out.println("The string \"" + input + "\" is NOT a palindrome.");
        }

        scanner.close();
    }

    // Function to check palindrome using Deque
    public static boolean isPalindrome(String str) {
        // Normalize string: remove spaces and convert to lower case
        str = str.replaceAll("\\s+", "").toLowerCase();

        Deque<Character> deque = new LinkedList<>();

        // Add all characters to the deque
        for (char ch : str.toCharArray()) {
            deque.addLast(ch);
        }

        // Compare front and rear characters
        while (deque.size() > 1) {
            if (!deque.removeFirst().equals(deque.removeLast())) {
                return false;
            }
        }

        return true;
    }
}