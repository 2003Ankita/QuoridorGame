class SlidingTile {
    private final int value;

    /**
     * Creates a tile with the given numeric value.
     * Value 0 typically represents an empty tile.
     *
     * @param value the number on this tile
     */
    SlidingTile(int value) { this.value = value; }

    /**
     * @return the numeric value of this tile.
     */
    int getValue() { return value; }

    /**
     * @return true if this tile is empty (value == 0), false otherwise.
     */
    boolean isEmpty() { return value == 0; }
}