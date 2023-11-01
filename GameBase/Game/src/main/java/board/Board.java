package board;

import java.util.Map;

/**
 * The Board class represents the game board for the 2D maze game.
 * It contains cells, walls, and barriers, and provides methods to create and
 * update the game board.
 */
public class Board {
    /**
     * A map that associates positions with cells on the game board.
     */
    public Map<Position, Cell> cells;

    /**
     * The walls that define the boundaries of the game board.
     */
    public Wall walls;

    /**
     * The barriers placed on the game board to create obstacles for the player.
     */
    public Barrier barriers;

    /**
     * Constructs a new game board with default values for cells, walls, and barriers.
     */
    public Board() {
        for (int i = 0; i < 8; i++){
            for (int j = 0; j < 8; j++){
                Position p = new Position(i, j);
                Cell c = new Cell();
                cells.put(p, c);
            }
            System.out.println("Made 8 cells in the " + i + " rows");
        }

        
    }

    /**
     * Creates the initial game board, setting up cells, walls, and barriers.
     */
    public void createBoard() {
    }

    /**
     * Updates the game board to reflect changes in the game state, such as
     * player movement and interaction with cells.
     */
    public void updateBoard() {

    }
}
