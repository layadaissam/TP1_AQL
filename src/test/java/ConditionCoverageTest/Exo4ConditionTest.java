
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Exo4ConditionTest {

    @Test
    void testDeltaNegatif() {
        assertNull(QuadraticEquation.solve(1, 1, 1));
    }

    @Test
    void testDeltaZero() {
        double[] res = QuadraticEquation.solve(1, -2, 1);
        assertArrayEquals(new double[]{1.0}, res, 0.0001);
    }

    @Test
    void testDeltaPositif() {
        double[] res = QuadraticEquation.solve(1, -5, 6);
        assertArrayEquals(new double[]{3.0, 2.0}, res, 0.0001);
    }

    @Test
    void testAZero() {
        assertThrows(IllegalArgumentException.class, () -> QuadraticEquation.solve(0, 1, 1));
    }
}