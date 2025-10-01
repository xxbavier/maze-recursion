/**
 * Class representing a position on a map.
 * This class is used to create an object for points on a map. It can be used to
 * convert the points to a string representation, and can be used to get either
 * the row or column. The class also has an equal function that can be used to
 * compare position objects.
 * 
 * @author Xavier Engelbrecht
 * @version Apr 14, 2025
 */
public class Position {
    private int row;
    private int col;

    /**
     * Represents a position in a 2D grid with a specific row and column.
     *
     * @param row The row index of the position.
     * @param col The column index of the position.
     */
    public Position(int row, int col) {
        this.row = row;
        this.col = col;
    }

    /**
     * Retrieves the row index of the current position.
     *
     * @return the row index as an integer.
     */
    public int getRow() {
        return row;
    }

    /**
     * Retrieves the column index of the current position.
     *
     * @return the column index as an integer.
     */
    public int getCol() {
        return col;
    }

    /**
     * Compares this Position object to another object to determine if they are
     * equal.
     * Two Position objects are considered equal if they have the same row and
     * column values.
     *
     * @param arg The object to compare with this Position.
     * @return true if the specified object is a Position with the same row and
     *         column values, false otherwise.
     */
    public boolean equals(Object arg) {
        if (arg instanceof Position) {
            Position other = (Position) arg;
            if (row == other.getRow() && col == other.getCol()) {
                return true;
            }
        }

        return false;
    }

    /**
     * Returns a string representation of the Position object in the format
     * "(row,col)".
     * 
     * @return A string representing the position with the row and column values.
     */
    public String toString() {
        String rowStr = String.valueOf(row);
        String colStr = String.valueOf(col);
        return "(" + rowStr + ", " + colStr + ")";
    }
}
