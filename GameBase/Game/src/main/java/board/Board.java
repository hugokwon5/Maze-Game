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
     * size of all sides of the board
     */
    public int length;
    /**
     * Constructs a new game board with default values for cells, walls, and barriers.
     */
    public Board() {
        length = 8;
        for (int i = 0; i < length; i++){
            for (int j = 0; j < length; j++){
                Position p = new Position(i, j);
                Cell c = new Cell(p);
                cells.put(p, c);
            }
            System.out.println("Made 8 cells in the " + i + " rows");
        }

        for (int i = 0; i < length; i++){
            Position p = new Position(0, i);
            Wall w1 = new Wall(cells.get(p));
            cells.get(p).elements.add(w1);

            Position p2 = new Position(length-1, i);
            Wall w2 = new Wall(cells.get(p2));
            cells.get(p2).elements.add(w2);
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
