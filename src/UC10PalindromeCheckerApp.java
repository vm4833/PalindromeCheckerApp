import java.util.Scanner;

public class UC10PalindromeCheckerApp {

    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println("   UC10: Case-Insensitive & Space-Ignored Palindrome Checker");
        System.out.println("=================================");

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string to check for palindrome: ");
        String input = scanner.nextLine();
        scanner.close();

        // Normalize string: remove spaces and convert to lowercase
        String normalized = normalizeString(input);

        if (isPalindrome(normalized)) {
            System.out.println("The string \"" + input + "\" is a palindrome (case & space ignored).");
        } else {
            System.out.println("The string \"" + input + "\" is NOT a palindrome (case & space ignored).");
        }
    }

    // Normalize string by removing spaces and converting to lowercase
    private static String normalizeString(String str) {
        return str.replaceAll("\\s+", "").toLowerCase();
    }

    // Check palindrome using simple comparison
    private static boolean isPalindrome(String str) {
        int start = 0;
        int end = str.length() - 1;

        while (start < end) {
            if (str.charAt(start) != str.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }

        return true;
    }
}