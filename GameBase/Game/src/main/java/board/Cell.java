package board;

import reward.Punishment;
import reward.Reward;

/**
 * The Cell class represents a cell on the game board. Cells can contain rewards,
 * punishments, and have different types. Players can interact with cells by
 * collecting rewards or experiencing punishments.
 */
public class Cell {
    /**
     * The reward associated with this cell, if any.
     */
    public Reward reward;

    /**
     * The punishment associated with this cell, if any.
     */
    public Punishment punishment;

    /**
     * The type of the cell, indicating its characteristics on the game board.
     */
    public CellTypeEnum type;

    /**
     * Checks if the cell is empty, meaning it doesn't contain a reward or punishment.
     *
     * @return true if the cell is empty, false otherwise.
     */
    public boolean isEmpty() {
        return true;
    }

    /**
     * Allows the player to interact with the cell, which may involve collecting
     * a reward or experiencing a punishment.
     */
    public void interact() {

    }
}
