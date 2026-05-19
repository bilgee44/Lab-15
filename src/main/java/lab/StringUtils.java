package lab;

public class StringUtils {

    public String reverse(String s) {
        if (s == null) {
            throw new NullPointerException("Input string must not be null");
        }
        return new StringBuilder(s).reverse().toString();
    }

    public boolean isPalindrome(String s) {
        if (s == null) return false;
        String cleaned = s.replaceAll("\\s+", "").toLowerCase();
        return cleaned.equals(reverse(cleaned));
    }

    public boolean isNullOrEmpty(String s) {
        return s == null || s.isEmpty();
    }
}
