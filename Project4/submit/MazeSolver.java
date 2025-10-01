import java.io.FileNotFoundException;

/**
 * MazeSolver solver code, based on code by Lewis & Chase.
 * Uses recursion to solve the puzzle.
 *
 * @author
 */
public class MazeSolver extends Maze {
    private CELL[][] grid;
    private Position startPosition;
    private Position targetPosition;

    /**
     * Constructs a MazeSolver object and initializes it by reading the maze data
     * from the specified input file.
     *
     * @param inputFile The path to the input file containing the maze data.
     * @throws FileNotFoundException If the specified input file is not found.
     */
    public MazeSolver(String inputFile) {
        try {
            readFile(inputFile);
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + inputFile);
        }
    }

    /**
     * Retrieves the grid representing the maze.
     *
     * @return A 2D array of CELL objects representing the maze grid.
     */
    public CELL[][] getGrid() {
        return grid;
    }

    /**
     * Sets the grid for the maze solver.
     *
     * @param g A 2D array of CELL objects representing the maze grid.
     */
    public void setGrid(CELL[][] g) {
        grid = g;
    }

    /**
     * Sets the starting position for the maze traversal.
     *
     * @param p The starting position represented as a Position object.
     */
    public void setStartPosition(Position p) {
        startPosition = p;
    }

    /**
     * Retrieves the starting position of the maze.
     *
     * @return the starting position as a {@link Position} object.
     */
    public Position getStartPosition() {
        return startPosition;
    }

    /**
     * Sets the target position in the maze.
     *
     * @param p The target position to be set, represented as a Position object.
     */
    public void setTargetPosition(Position p) {
        targetPosition = p;
    }

    /**
     * Retrieves the target position in the maze.
     *
     * @return the target position as a {@link Position} object.
     */
    public Position getTargetPosition() {
        return targetPosition;
    }

    /**
     * Checks if the given position is the target position.
     *
     * @param p The position to check.
     * @return true if the given position is the target position, false otherwise.
     */
    public boolean positionIsTarget(Position p) {
        return p.equals(targetPosition);
    }

    /**
     * Checks if the specified position (row, col) is within the bounds of the maze.
     *
     * @param row The row index to check.
     * @param col The column index to check.
     * @return true if the position is within the valid range of the maze; false
     *         otherwise.
     */
    public boolean positionIsValid(int row, int col) {
        return row >= 0 && row < getSize() && col >= 0 && col < getSize();
    }

    /**
     * Checks if the given position is valid within the maze.
     * A position is considered valid if it satisfies the conditions
     * defined in the overloaded positionIsValid method that takes
     * row and column as parameters.
     *
     * @param p The position to check, represented as a Position object.
     * @return true if the position is valid, false otherwise.
     */
    public boolean positionIsValid(Position p) {
        return positionIsValid(p.getRow(), p.getCol());
    }

    /**
     * Checks if a given position in the maze is available for traversal.
     * A position is considered available if it is valid within the maze boundaries
     * and the cell at that position is either open or contains a gold coin.
     *
     * @param p The position to check, represented as a Position object.
     * @return true if the position is valid and the cell is open or contains a gold
     *         coin; false otherwise.
     */
    public boolean positionIsAvailable(Position p) {
        return positionIsValid(p)
                && ((grid[p.getRow()][p.getCol()] == CELL.OPEN)
                        || (grid[p.getRow()][p.getCol()] == CELL.GOLDCOIN));
    }

    /**
     * Checks if the specified position contains a gold coin.
     *
     * @param p The position to check, represented as a {@link Position} object.
     * @return {@code true} if the position is valid and contains a gold coin;
     *         {@code false} otherwise.
     */
    public boolean positionHasGold(Position p) {
        return positionIsValid(p) && (grid[p.getRow()][p.getCol()] == CELL.GOLDCOIN);
    }

    /**
     * Marks the specified position in the maze as visited.
     *
     * @param p The position to mark as visited. It must be a valid position within
     *          the maze.
     * @throws IllegalAccessException If the specified position is invalid or out of
     *                                bounds.
     */
    public void markAsVisited(Position p) throws IllegalAccessException {
        if (positionIsValid(p)) {
            grid[p.getRow()][p.getCol()] = CELL.VISITED;
        } else {
            throw new IllegalAccessException("Invalid position.");
        }
    }

    /**
     * Marks the specified position in the maze grid as part of the path.
     *
     * @param p The position to be marked as part of the path.
     * @throws IllegalAccessException If the specified position is invalid.
     */
    public void markAsPath(Position p) throws IllegalAccessException {
        if (positionIsValid(p)) {
            grid[p.getRow()][p.getCol()] = CELL.PATH;
        } else {
            throw new IllegalAccessException("Invalid position.");
        }
    }

    /**
     * Attempts to traverse the maze starting from the given position.
     * This method uses a recursive depth-first search approach to find a path
     * from the starting position to the target position in the maze.
     *
     * @param p The current position in the maze to evaluate.
     * @return true if a path to the target position is found, false otherwise.
     * @throws IllegalAccessException If an invalid position is accessed during
     *                                traversal.
     *
     *                                The traversal process:
     *                                - Checks if the current position is the target
     *                                position. If so, marks it as part of the path
     *                                and returns true.
     *                                - Verifies if the current position is
     *                                available for traversal. If not, returns
     *                                false.
     *                                - Marks the current position as visited to
     *                                avoid revisiting it.
     *                                - Recursively attempts to traverse in all four
     *                                possible directions (up, right, down, left).
     *                                - If any of the recursive calls return true,
     *                                marks the current position as part of the
     *                                path.
     */
    public boolean traverse(Position p) throws IllegalAccessException {
        if (positionIsTarget(p)) {
            markAsPath(p);
            return true;
        }

        if (!positionIsAvailable(p)) {
            return false;
        }

        markAsVisited(p);

        Position[] pHolders = {
            new Position(p.getRow() - 1, p.getCol()),
            new Position(p.getRow(), p.getCol() + 1),
            new Position(p.getRow() + 1, p.getCol()),
            new Position(p.getRow(), p.getCol() - 1)
        };

        boolean result = traverse(pHolders[0]) || traverse(pHolders[1]) || traverse(pHolders[2])
                || traverse(pHolders[3]);

        if (result) {
            markAsPath(p);
        }

        return result;
    }

    /**
     * Recursively collects gold coins from a maze starting at the given position.
     * 
     * This method checks if the current position is available and contains gold.
     * If so, it collects the gold and marks the position as visited. It then
     * recursively explores all adjacent positions (up, right, down, left) to
     * collect additional gold coins.
     * 
     * @param p The starting position to begin collecting gold coins.
     * @return The total number of gold coins collected from the maze.
     * @throws IllegalAccessException If an invalid position is accessed during
     *                                traversal.
     */
    public int pickupGoldCoins(Position p) throws IllegalAccessException {
        int coins = 0;

        if (!positionIsAvailable(p)) {
            return 0;
        }

        if (positionHasGold(p)) {
            coins++;
        }

        markAsVisited(p);

        int row = p.getRow();
        int col = p.getCol();

        Position[] pHolders = {
            new Position(row - 1, col),
            new Position(row, col + 1),
            new Position(row + 1, col),
            new Position(row, col - 1)
        };

        for (Position next : pHolders) {
            coins += pickupGoldCoins(next);
        }

        return coins;
    }
}
