import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class UC6PalindromeCheckerApp {

    public static void main(String[] args) {
        String word = "level";  // Example string

        // Initialize queue and stack
        Queue<Character> queue = new LinkedList<>();
        Stack<Character> stack = new Stack<>();

        // Enqueue and push characters
        for (char c : word.toCharArray()) {
            queue.add(c);   // FIFO
            stack.push(c);  // LIFO
        }

        // Compare dequeue and pop
        boolean isPalindrome = true;
        while (!queue.isEmpty()) {
            if (!queue.poll().equals(stack.pop())) {
                isPalindrome = false;
                break;
            }
        }

        // Print result
        if (isPalindrome) {
            System.out.println(word + " is a palindrome.");
        } else {
            System.out.println(word + " is NOT a palindrome.");
        }
    }
}