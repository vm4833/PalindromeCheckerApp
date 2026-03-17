import java.util.Scanner;

public class UC9PalindromeCheckerApp {

    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println("   UC9: Recursive Palindrome Checker");
        System.out.println("=================================");

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string to check for palindrome: ");
        String input = scanner.nextLine();
        scanner.close();

        // Normalize string: remove spaces, convert to lowercase
        input = input.replaceAll("\\s+", "").toLowerCase();

        if (isPalindromeRecursive(input, 0, input.length() - 1)) {
            System.out.println("The string \"" + input + "\" is a palindrome.");
        } else {
            System.out.println("The string \"" + input + "\" is NOT a palindrome.");
        }
    }

    // Recursive method to check palindrome
    public static boolean isPalindromeRecursive(String str, int start, int end) {
        if (start >= end) {
            // Base case: crossed pointers
            return true;
        }
        if (str.charAt(start) != str.charAt(end)) {
            return false;
        }
        return isPalindromeRecursive(str, start + 1, end - 1);
    }
}