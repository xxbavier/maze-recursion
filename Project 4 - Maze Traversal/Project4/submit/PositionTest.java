import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit tests for the Position class.
 */
public class PositionTest {
    /**
     * Tests the constructor and getter methods of the Position class.
     * Verifies that the row and column values are correctly set during
     * object creation and can be retrieved using the respective getter methods.
     */
    @Test
    public void testConstructorAndGetters() {
        Position position = new Position(3, 5);
        assertEquals(3, position.getRow());
        assertEquals(5, position.getCol());
    }

    /**
     * Tests the equals method of the Position class to verify that it correctly
     * identifies two Position objects as equal when they have the same row and
     * column values.
     *
     * This test creates two Position objects with identical coordinates (2, 4)
     * and asserts that the equals method returns true, indicating that the two
     * positions are considered equal.
     */
    @Test
    public void testEqualMethodWithEqualPositions() {
        Position position1 = new Position(2, 4);
        Position position2 = new Position(2, 4);
        assertTrue(position1.equals(position2));
    }

    /**
     * Tests the equals method of the Position class with two different Position
     * objects.
     * Verifies that the equals method returns false when comparing two Position
     * objects
     * with different row and column values.
     */
    @Test
    public void testEqualMethodWithDifferentPositions() {
        Position position1 = new Position(1, 3);
        Position position2 = new Position(2, 4);
        assertFalse(position1.equals(position2));
    }

    /**
     * Tests the equals method of the Position class to ensure it returns false
     * when comparing a Position object with a non-Position object.
     * 
     * This test verifies that the equals method correctly handles cases where
     * the input object is not an instance of the Position class, maintaining
     * the contract of the equals method.
     */
    @Test
    public void testEqualMethodWithNonPositionObject() {
        Position position = new Position(1, 1);
        String nonPositionObject = "Not a Position";
        assertFalse(position.equals(nonPositionObject));
    }

    /**
     * Tests the {@link Position#toString()} method to ensure it correctly
     * formats the position as a string in the format "(x, y)".
     * Verifies that a Position object with coordinates (3, 7) is
     * represented as the string "(3, 7)".
     */
    @Test
    public void testToString() {
        Position position = new Position(3, 7);
        assertEquals("(3, 7)", position.toString());
    }
}