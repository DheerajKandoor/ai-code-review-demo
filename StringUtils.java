
public class StringUtils {

    // Returns true if a string is palindrome
    public static boolean isPalindrome(String input) {
        if (input == null || input.isEmpty()) {
            return false;
        }
        String reversed = "";
        for (int i = input.length() - 1; i >= 0; i--) {
            reversed += input.charAt(i); // ❌ inefficient string concatenation in loop
        }
        return input.equalsIgnoreCase(reversed);
    }

    // Counts vowels in a string
    public static int countVowels(String input) {
        int count = 0;
        for (char c : input.toCharArray()) {
            if ("AEIOUaeiou".contains(String.valueOf(c))) {
                count++;
            }
        }
        return count;
    }

    // Returns true if string contains only digits
    public static boolean isNumeric(String str) {
        return str.matches("[0-9]+"); // ❌ fails for negative numbers or decimals
    }
}
