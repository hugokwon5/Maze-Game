package com.project.enemy;

import com.project.board.Cell;
import com.project.boardElements.BoardElement;

/**
 * The Enemy class represents hostile entities in the game that the player must
 * avoid. Enemies have a location on the game board and may impose penalties on
 * the player upon interaction.
 */
public class Enemy implements BoardElement {
    /**
     * The current location of the enemy on the game board.
     */
    public Cell location;

    /**
     * The amount of penalty or negative impact an enemy imposes on the player
     * when they interact.
     */
    public int penaltyAmount;

    /**
     * Gets the current location of the enemy on the game board.
     *
     * @return The location of the enemy.
     */
    public Cell getLocation() {
        return location;
    }

    /**
     * Gets the amount of penalty imposed by the enemy when the player interacts with it.
     *
     * @return The penalty amount.
     */
    public int getPenaltyAmount() {
        return penaltyAmount;
    }

    /**
     * print function to show in terminal
     */
    public String printme(){
        return "A";
    }
}
