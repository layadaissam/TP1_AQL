
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Exo3ConditionTest {

    @Test
    void testTrouveMilieu() {
        int[] tab = {1, 3, 5, 7, 9};
        assertEquals(2, BinarySearch.binarySearch(tab, 5));
    }

    @Test
    void testNonTrouve() {
        int[] tab = {1, 3, 5, 7, 9};
        assertEquals(-1, BinarySearch.binarySearch(tab, 4));
    }

    @Test
    void testPremierElement() {
        int[] tab = {10, 20, 30};
        assertEquals(0, BinarySearch.binarySearch(tab, 10));
    }

    @Test
    void testDernierElement() {
        int[] tab = {10, 20, 30};
        assertEquals(2, BinarySearch.binarySearch(tab, 30));
    }

    @Test
    void testTableauTaille1() {
        assertEquals(0, BinarySearch.binarySearch(new int[]{42}, 42));
    }

    @Test
    void testTableauVide() {
        assertEquals(-1, BinarySearch.binarySearch(new int[]{}, 5));
    }

    @Test
    void testNull() {
        assertThrows(NullPointerException.class, () -> BinarySearch.binarySearch(null, 5));
    }
}