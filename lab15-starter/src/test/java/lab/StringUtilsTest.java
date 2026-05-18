package lab;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StringUtilsTest {

    private final StringUtils utils = new StringUtils();

    @Test
    void testReverseEmptyString() {
        assertEquals("", utils.reverse(""));
    }

    @Test
    void testReverseSingleCharacter() {
        assertEquals("a", utils.reverse("a"));
    }

    @Test
    void testReverseAsciiString() {
        assertEquals("olleh", utils.reverse("hello"));
    }

    @Test
    void testReverseUnicodeString() {
        assertEquals("нйас", utils.reverse("сайн"));
    }

    @Test
    void testReverseNull() {
        assertThrows(NullPointerException.class, () -> {
            utils.reverse(null);
        });
    }

    @Test
    void testPalindromeTrue() {
        assertTrue(utils.isPalindrome("level"));
    }

    @Test
    void testPalindromeWithSpaces() {
        assertTrue(utils.isPalindrome("n u r s e s r u n"));
    }

    @Test
    void testPalindromeFalse() {
        assertFalse(utils.isPalindrome("hello"));
    }

    @Test
    void testPalindromeNull() {
        assertFalse(utils.isPalindrome(null));
    }

    @Test
    void testIsNullOrEmptyNull() {
        assertTrue(utils.isNullOrEmpty(null));
    }

    @Test
    void testIsNullOrEmptyEmpty() {
        assertTrue(utils.isNullOrEmpty(""));
    }

    @Test
    void testIsNullOrEmptyFalse() {
        assertFalse(utils.isNullOrEmpty("java"));
    }

    @Test
    void testCountVowels() {
        assertEquals(2, utils.countVowels("hello"));
    }

    @Test
    void testCountVowelsUppercase() {
        assertEquals(5, utils.countVowels("AEIOU"));
    }

    @Test
    void testCountVowelsNull() {
        assertEquals(0, utils.countVowels(null));
    }
}