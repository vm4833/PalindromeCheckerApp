import java.util.Scanner;

// UC11: Object-Oriented Palindrome Service
public class UC11PalindromeCheckerApp {

    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println("   UC11: Object-Oriented Palindrome Service");
        System.out.println("=================================");

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string to check for palindrome: ");
        String input = scanner.nextLine();
        scanner.close();

        // Create PalindromeChecker instance
        PalindromeChecker checker = new PalindromeChecker(input);

        // Check and print result
        if (checker.checkPalindrome()) {
            System.out.println("The string \"" + input + "\" is a palindrome.");
        } else {
            System.out.println("The string \"" + input + "\" is NOT a palindrome.");
        }
    }
}

// Encapsulated class for palindrome logic
class PalindromeChecker {
    private String text;

    // Constructor
    public PalindromeChecker(String text) {
        // Normalize string: remove spaces, convert to lowercase
        this.text = text.replaceAll("\\s+", "").toLowerCase();
    }

    // Method to check palindrome
    public boolean checkPalindrome() {
        int start = 0;
        int end = text.length() - 1;

        while (start < end) {
            if (text.charAt(start) != text.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}