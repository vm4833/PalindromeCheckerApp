import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Stack;
import java.util.Scanner;

public class UC13PalindromeCheckerApp {

    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println("   UC13: Palindrome Performance Comparison");
        System.out.println("=================================");

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string to test: ");
        String input = scanner.nextLine();
        scanner.close();

        // Run Stack approach
        long startStack = System.nanoTime();
        boolean resultStack = stackPalindrome(input);
        long endStack = System.nanoTime();

        // Run Deque approach
        long startDeque = System.nanoTime();
        boolean resultDeque = dequePalindrome(input);
        long endDeque = System.nanoTime();

        System.out.println("\nResults:");
        System.out.println("Stack approach: " + resultStack + ", Time: " + (endStack - startStack) + " ns");
        System.out.println("Deque approach: " + resultDeque + ", Time: " + (endDeque - startDeque) + " ns");
    }

    // Stack-based palindrome checker
    private static boolean stackPalindrome(String text) {
        text = text.replaceAll("\\s+", "").toLowerCase();
        Stack<Character> stack = new Stack<>();
        for (char c : text.toCharArray()) {
            stack.push(c);
        }
        for (char c : text.toCharArray()) {
            if (c != stack.pop()) return false;
        }
        return true;
    }

    // Deque-based palindrome checker
    private static boolean dequePalindrome(String text) {
        text = text.replaceAll("\\s+", "").toLowerCase();
        Deque<Character> deque = new ArrayDeque<>();
        for (char c : text.toCharArray()) {
            deque.addLast(c);
        }
        while (deque.size() > 1) {
            if (!deque.removeFirst().equals(deque.removeLast())) return false;
        }
        return true;
    }
}