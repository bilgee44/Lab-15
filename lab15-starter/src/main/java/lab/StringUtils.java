package lab;

/**
 * String utility methods.
 */
public class StringUtils {

    /**
     * Reverses the characters of a given string.
     *
     * <p>
     * Examples:
     * 
     * <pre>
     *   reverse("")        → ""
     *   reverse("a")       → "a"
     *   reverse("hello")   → "olleh"
     *   reverse("сайн")   → "нйас"
     * </pre>
     *
     * @param s the input string (must not be null)
     * @return a new string with characters in reversed order
     * @throws NullPointerException if s is null
     */
    public String reverse(String s) {
        if (s == null) {
            throw new NullPointerException("Input string must not be null");
        }
        return new StringBuilder(s).reverse().toString();
    }

    /**
     * Checks whether a string is a palindrome (case-insensitive, ignores spaces).
     */
    public boolean isPalindrome(String s) {
        if (s == null)
            return false;
        String cleaned = s.replaceAll("\\s+", "").toLowerCase();
        String reversed = reverse(cleaned);
        return cleaned.equals(reversed);
    }

    /**
     * Returns true if the string is null or empty.
     */
    public boolean isNullOrEmpty(String s) {
        return s == null || s.isEmpty();
    }

    /**
     * Counts the number of vowels in the string (case-insensitive).
     */
    public int countVowels(String s) {
        if (s == null)
            return 0;
        int count = 0;
        for (char c : s.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(c) >= 0)
                count++;
        }
        return count;
    }
}
