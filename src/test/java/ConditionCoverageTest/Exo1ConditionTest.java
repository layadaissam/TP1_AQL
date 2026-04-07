
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Exo1ConditionTest {

    @Test
    void testNull() {
        assertThrows(NullPointerException.class, () -> Palindrome.isPalindrome(null));
    }

    @Test
    void testPalindromeSimple() {
        assertTrue(Palindrome.isPalindrome("kayak"));
    }

    @Test
    void testPalindromePhrase() {
        assertTrue(Palindrome.isPalindrome("Esope reste ici et se repose"));
    }

    @Test
    void testNonPalindrome() {
        assertFalse(Palindrome.isPalindrome("hello"));
    }

    @Test
    void testVide() {
        assertTrue(Palindrome.isPalindrome(""));
    }

    @Test
    void testEspacesSeulement() {
        assertTrue(Palindrome.isPalindrome("   "));
    }
}