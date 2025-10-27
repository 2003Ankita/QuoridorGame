/**
 * Represents a single game piece (or token) that has an associated numeric value.
 * The value is assigned when the Piece is created and cannot be changed later.
 */
class Piece {
    /** The numeric value associated with this piece. This field is immutable. */

    private final int value;
    Piece(int value) { this.value = value; }
    /**
     * Returns the numeric value of this piece.
     *
     * @return the value that was assigned when this Piece was created.
     */
    public int getValue() { return value; }

}