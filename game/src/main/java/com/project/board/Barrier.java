package com.project.board;

/**
 * The Barrier class represents a obstacle on the 2D game board.
 * Barriers can be placed in different positions on the game board to create
 * obstacles that the character must navigate around.
 */
public class Barrier {
    /**
     * The length of the barrier, indicating the number of cells it occupies
     * horizontally.
     */
    public int length;

    /**
     * The width of the barrier, indicating the number of cells it occupies
     * vertically.
     */
    public int width;

    /**
     * The position of the barrier on the game board.
     */
    public Position position;

    /**
     * Constructs a new Barrier with default values for length, width, and position.
     */
    public Barrier() {

    }

    /**
     * Sets the position of the barrier on the game board.
     *
     * @param i1 The x-coordinate of the position.
     * @param i2 The y-coordinate of the position.
     */
    public void setPosition(int i1, int i2) {

    }

    /**
     * Gets the current position of the barrier on the game board.
     *
     * @return The position of the barrier.
     */
    public Position getPosition() {
        return position;
    }
}
