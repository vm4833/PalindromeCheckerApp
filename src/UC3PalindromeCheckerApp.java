public class UC3PalindromeCheckerApp { public static void main(String[] args) {
        String word = "racecar";  // Example string
        String reversed = "";

        // Reverse the string using a loop
        for (int i = word.length() - 1; i >= 0; i--) {
            reversed += word.charAt(i);
        }

        // Compare original and reversed string
        if (word.equals(reversed)) {
            System.out.println(word + " is a palindrome.");
        } else {
            System.out.println(word + " is NOT a palindrome.");
        }
    }
    
}
