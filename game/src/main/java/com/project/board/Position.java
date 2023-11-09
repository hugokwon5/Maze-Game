package com.project.board;

/**
 * The Position class represents a 2D position with x and y coordinates.
 * It is commonly used in the game to represent the location of entities on the game board.
 */
public class Position {
    /**
     * The x-coordinate of the position.
     */
    public int x_value;

    /**
     * The y-coordinate of the position.
     */
    public int y_value;

    /**
     * Constructs a new Position with the specified x and y coordinates.
     *
     * @param x The x-coordinate.
     * @param y The y-coordinate.
     */
    public Position(int x, int y) {
        x_value = x;
        y_value = y;
    }

    /**
     * Sets the position to the specified x and y coordinates.
     *
     * @param x The new x-coordinate.
     * @param y The new y-coordinate.
     */
    public void setPosition(int x, int y) {
        x_value = x;
        y_value = y;
    }

    /**
     * Gets the current x-coordinate of the position.
     *
     * @return The x-coordinate of the position.
     */
    public int getX_value() {
        return x_value;
    }

    /**
     * Gets the current y-coordinate of the position.
     *
     * @return The y-coordinate of the position.
     */
    public int getY_value() {
        return y_value;
    }
}
