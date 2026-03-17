public class UC4PalindromeCheckerApp {public static void main(String[] args) {
        String word = "level";  // Example string
        char[] chars = word.toCharArray();  // Convert string to char array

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

        if (isPalindrome) {
            System.out.println(word + " is a palindrome.");
        } else {
            System.out.println(word + " is NOT a palindrome.");
        }
    }
    
}
