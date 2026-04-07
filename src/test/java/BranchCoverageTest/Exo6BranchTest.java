import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Exo6BranchTest {

    @Test
    void testFizzBuzz() {
        assertEquals("FizzBuzz", FizzBuzz.fizzBuzz(15));
    }

    @Test
    void testFizz() {
        assertEquals("Fizz", FizzBuzz.fizzBuzz(3));
    }

    @Test
    void testBuzz() {
        assertEquals("Buzz", FizzBuzz.fizzBuzz(5));
    }

    @Test
    void testNombreNormal() {
        assertEquals("7", FizzBuzz.fizzBuzz(7));
    }

    @Test
    void testN1() {
        assertEquals("1", FizzBuzz.fizzBuzz(1));
    }

    @Test
    void testNegatifEtZero() {
        assertThrows(IllegalArgumentException.class, () -> FizzBuzz.fizzBuzz(0));
        assertThrows(IllegalArgumentException.class, () -> FizzBuzz.fizzBuzz(-5));
    }
}