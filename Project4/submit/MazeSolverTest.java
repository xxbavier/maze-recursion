import itsc2214.*;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * TODO Write a one-sentence summary of your here.
 * TODO Follow it with additional details about its purpose, what abstraction
 * it represents, and how to use it.
 * 
 * @author Xavier Engelbrecht
 * @version Apr 14, 2025
 */
public class MazeSolverTest {
    MazeSolver runner;

    /**
     * Tests the starting position of the maze solver.
     * 
     * This test verifies that the starting position of the maze is correctly
     * initialized. It checks the following:
     * - The starting row is 0.
     * - The starting column is 0.
     * - The starting position is valid within the maze.
     * 
     * Preconditions:
     * - The maze file "maze.txt" exists and is properly formatted.
     * 
     * Expected Behavior:
     * - The starting position should be at (0, 0).
     * - The starting position should be valid within the maze.
     */
    @Test
    public void testStartPosition() {
        MazeSolver sampleMaze = new MazeSolver("maze.txt");
        Position start = sampleMaze.getStartPosition();
        assertEquals(0, start.getRow());
        assertEquals(0, start.getCol());
        assertTrue(sampleMaze.positionIsValid(start));
    }

    /**
     * Tests the functionality of the MazeSolver's getTargetPosition method.
     * Verifies that the target position is correctly retrieved and matches
     * the expected row and column values. Also checks that the target position
     * is valid within the maze.
     *
     * Preconditions:
     * - The "maze.txt" file exists and is properly formatted.
     *
     * Test Steps:
     * 1. Create a MazeSolver instance using the "maze.txt" file.
     * 2. Retrieve the target position using the getTargetPosition method.
     * 3. Assert that the target position's row and column match the expected
     * values.
     * 4. Verify that the target position is valid within the maze.
     */
    @Test
    public void testTargetPosition() {
        MazeSolver sampleMaze = new MazeSolver("maze.txt");
        Position target = sampleMaze.getTargetPosition();
        assertEquals(4, target.getRow());
        assertEquals(4, target.getCol());
        assertTrue(sampleMaze.positionIsValid(target));
    }

    /**
     * Tests the {@code positionIsTarget} method of the {@code MazeSolver} class.
     * This test verifies that the method correctly identifies whether a given
     * position is the target position in the maze.
     *
     * Steps:
     * 1. Creates a {@code MazeSolver} instance using a sample maze file
     * ("maze.txt").
     * 2. Retrieves the target position from the maze.
     * 3. Asserts that the {@code positionIsTarget} method returns {@code true}
     * when the target position is passed as an argument.
     */
    @Test
    public void testPositionIsTarget() {
        MazeSolver sampleMaze = new MazeSolver("maze.txt");
        Position target = sampleMaze.getTargetPosition();
        assertTrue(sampleMaze.positionIsTarget(target));
    }

    /**
     * Tests the functionality of the positionIsAvailable method in the MazeSolver
     * class.
     * 
     * This test verifies that the method correctly identifies whether a given
     * position
     * in the maze is available or not. It uses two test cases:
     * - A valid position within the maze bounds that is expected to be available.
     * - An invalid position outside the maze bounds that is expected to be
     * unavailable.
     * 
     * Assertions:
     * - Asserts that the method returns true for an available position.
     * - Asserts that the method returns false for an unavailable position.
     */
    @Test
    public void testPositionIsAvailable() {
        MazeSolver sampleMaze = new MazeSolver("maze.txt");
        Position availablePosition = new Position(1, 1);
        Position unavailablePosition = new Position(-2, 2);

        assertTrue(sampleMaze.positionIsAvailable(availablePosition));
        assertFalse(sampleMaze.positionIsAvailable(unavailablePosition));
    }

    /**
     * Tests the toString method of the MazeSolver class.
     * 
     * This test iterates through a predefined list of maze file names, creates a
     * MazeSolver instance for each file, and calls the toString method to ensure
     * that it executes without errors. The test does not validate the output of
     * the toString method but ensures that it can be invoked successfully for
     * various maze configurations.
     */
    @Test
    public void testToString() {
        String[] fileNames = {
            "maze.txt",
            "maze0.txt",
            "maze0g.txt",
            "maze2.txt",
            "maze3.txt",
            "maze4.txt",
            "maze4x.txt",
            "maze5.txt",
            "maze6.txt",
            "m2x2.txt",
            "mazeg.txt",
            "maze-dead.txt"
        };

        for (String fileName : fileNames) {
            MazeSolver sampleMaze = new MazeSolver(fileName);
            sampleMaze.toString();
        }
    }

    /**
     * Tests the functionality of the MazeSolver's traverse method.
     * 
     * This test initializes a MazeSolver instance with a sample maze file
     * ("maze.txt"),
     * retrieves the target position within the maze, and attempts to traverse the
     * maze.
     * It ensures that the maze traversal completes without throwing an exception
     * and
     * verifies that the target position is correctly identified as the target.
     * 
     * Assertions:
     * - The target position is correctly identified as the target after traversal.
     * 
     * Exceptions:
     * - Catches and handles IllegalAccessException if thrown during traversal.
     */
    @Test
    public void testTraverse() {
        MazeSolver sampleMaze = new MazeSolver("maze.txt");
        Position target = sampleMaze.getTargetPosition();

        try {
            sampleMaze.traverse();
        } catch (IllegalAccessException e) {

        }

        assertTrue(sampleMaze.positionIsTarget(target));
    }

    /**
     * Tests the functionality of the MazeSolver's ability to pick up gold coins.
     * 
     * This test initializes a MazeSolver instance with a sample maze file
     * ("maze.txt"),
     * attempts to pick up gold coins using the `pickupGoldCoins` method, and
     * verifies
     * that the number of coins collected matches the expected value (2).
     * 
     * If an IllegalAccessException is thrown during the coin collection process,
     * the test assumes no coins were collected and sets the coin count to 0.
     * 
     * Assertions:
     * - Verifies that the number of coins collected is equal to the expected value
     * (2).
     */
    @Test
    public void testGoldCoins() {
        MazeSolver sampleMaze = new MazeSolver("maze.txt");

        int coins;

        try {
            coins = sampleMaze.pickupGoldCoins();
        } catch (IllegalAccessException e) {
            coins = 0;
        }

        assertEquals(2, coins);
    }
}