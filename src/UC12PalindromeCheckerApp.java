import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;
import java.util.Stack;

// UC12: Strategy Pattern for Palindrome Algorithms
public class UC12PalindromeCheckerApp {

    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println("   UC12: Strategy Pattern Palindrome Checker");
        System.out.println("=================================");

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string to check: ");
        String input = scanner.nextLine();
        scanner.close();

        // Choose strategy dynamically
        PalindromeStrategy strategy;

        if (input.length() <= 5) {
            // Small strings -> StackStrategy
            strategy = new StackStrategy();
        } else {
            // Longer strings -> DequeStrategy
            strategy = new DequeStrategy();
        }

        // Inject strategy and check palindrome
        if (strategy.isPalindrome(input)) {
            System.out.println("The string \"" + input + "\" is a palindrome using " + strategy.getClass().getSimpleName());
        } else {
            System.out.println("The string \"" + input + "\" is NOT a palindrome using " + strategy.getClass().getSimpleName());
        }
    }
}

// Strategy interface
interface PalindromeStrategy {
    boolean isPalindrome(String text);
}

// Stack-based palindrome strategy
class StackStrategy implements PalindromeStrategy {
    @Override
    public boolean isPalindrome(String text) {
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
}

// Deque-based palindrome strategy
class DequeStrategy implements PalindromeStrategy {
    @Override
    public boolean isPalindrome(String text) {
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