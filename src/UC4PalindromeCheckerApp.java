public class UC4PalindromeCheckerApp {
    public static void main(String[] args) {
        // Hardcoded example string
        String word = "level";

        // Convert string to char array
        char[] chars = word.toCharArray();

        // Two-pointer technique
        int start = 0;
        int end = chars.length - 1;
        boolean isPalindrome = true;

        while (start < end) {
            if (chars[start] != chars[end]) {
                isPalindrome = false;
                break;
            }
            start++;
            end--;
        }

        // Print the result
        if (isPalindrome) {
            System.out.println(word + " is a palindrome.");
        } else {
            System.out.println(word + " is NOT a palindrome.");
        }
    }
    
}
