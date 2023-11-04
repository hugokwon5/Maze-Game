package board;

import java.util.List;
import boardElements.BoardElement;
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

    public Cell north;
    public Cell south;
    public Cell east;
    public Cell west;

    /**
     * The type of the cell, indicating its characteristics on the game board.
     */
    public CellTypeEnum type;

    /**
     * List of all elements that are on the cell.
     */
    public List<BoardElement> elements;

    /**
     * Cells need to know where they are
     */
    public Position position;
    /**
     * Checks if the cell is empty, meaning it doesn't contain a reward or punishment.
     *
     * @return true if the cell is empty, false otherwise.
     */

    /**
     * contsruct a cell and set it's position to p
     * @param P
     */
    public Cell(Position p){
        position = p;
    }
    public boolean isEmpty() {
        return true;
    }

    /**
     * Allows the player to interact with the cell, which may involve collecting
     * a reward or experiencing a punishment.
     */
    public void interact() {

    }
    public boolean IsThereAWall(){
        return true;
    }
    /**
     * temp function to print it's position
     * @return
     */
    public String print(){
        String s = "" + position.x_value + position.y_value;
        return s;
    }
}
