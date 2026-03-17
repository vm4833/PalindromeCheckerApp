import java.util.Stack;

public class UC5PalindromeCheckerApp {

    public static void main(String[] args) {
        String word = "madam"; // Example string
        Stack<Character> stack = new Stack<>();

        // Push characters into the stack
        for (char c : word.toCharArray()) {
            stack.push(c);
        }

        // Pop characters and build reversed string
        String reversed = "";
        while (!stack.isEmpty()) {
            reversed += stack.pop();
        }

        // Compare original and reversed strings
        if (word.equals(reversed)) {
            System.out.println(word + " is a palindrome.");
        } else {
            System.out.println(word + " is NOT a palindrome.");
        }
    }
}