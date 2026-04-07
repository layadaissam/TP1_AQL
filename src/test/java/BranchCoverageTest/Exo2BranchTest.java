
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Exo2BranchTest {

    @Test
    void testNull() {
        assertThrows(NullPointerException.class, () -> Anagram.isAnagram(null, "a"));
        assertThrows(NullPointerException.class, () -> Anagram.isAnagram("a", null));
    }

    @Test
    void testAnagram() {
        assertTrue(Anagram.isAnagram("chien", "niche"));
        assertTrue(Anagram.isAnagram("listen", "silent"));
    }

    @Test
    void testNonAnagram() {
        assertFalse(Anagram.isAnagram("hello", "world"));
    }

    @Test
    void testLongueurDifferente() {
        assertFalse(Anagram.isAnagram("abc", "ab"));
    }

    @Test
    void testVide() {
        assertTrue(Anagram.isAnagram("", ""));
    }
}