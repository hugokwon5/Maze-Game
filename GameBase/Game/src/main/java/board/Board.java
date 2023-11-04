package board;

import java.util.Map;
import java.util.Random;

import com.badlogic.gdx.utils.Null;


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
        length = 8; // set length of side of board

        // create all cells in board
        for (int i = 0; i < length; i++){
            for (int j = 0; j < length; j++){
                Position p = new Position(i, j);
                Cell c = new Cell(p);
                cells.put(p, c);
            }
            System.out.println("Made 8 cells in the " + i + " rows");
        }
        
        //set cell ajacent cells
        for (int i = 0; i < length; i++){
            for (int j = 0; j < length; j++){
                Position current = new Position(i, j);
                Position up = new Position(i, j-1);
                Position down = new Position(i, j+1);
                Position left = new Position(i+1, j);
                Position right = new Position(i-1, j);
                if(i == 0){
                    cells.get(current).north = null;
                }
                else{
                cells.get(current).north = cells.get(up);
                }
                if(i == length -1){
                    cells.get(current).south = null;
                }
                else{
                cells.get(current).south = cells.get(down);
                }
                if(j == length -1){
                    cells.get(current).east = null;
                }
                else{
                cells.get(current).east = cells.get(left);
                }
                if(i == 0){
                    cells.get(current).west = null;
                }
                else{
                cells.get(current).west = cells.get(right);
                }
            }
        }

        // create top and bottum walls
        for (int i = 0; i < length; i++){
            Position p = new Position(0, i);
            Wall w1 = new Wall(cells.get(p));
            cells.get(p).elements.add(w1);

            Position p2 = new Position(length-1, i);
            Wall w2 = new Wall(cells.get(p2));
            cells.get(p2).elements.add(w2);
        }
        // create side walls
        for(int i =1; i < length -1; i++){
            Position p = new Position(i, 0);
            Wall w1 = new Wall(cells.get(p));
            cells.get(p).elements.add(w1);

            Position p2 = new Position(i, length-1);
            Wall w2 = new Wall(cells.get(p2));
            cells.get(p2).elements.add(w2);
        }

        //generate random number to put entrance and exit
        Random generator = new Random();
        int i1 = generator.nextInt(length-1);
        int i2 = generator.nextInt(3);
        int i3 = generator.nextInt(length-1);
        int i4 = generator.nextInt(3);
        while(i2 == i4){
            i4 = generator.nextInt(3); 
        }

        // replace wall with entrance
        Position p1 = new Position(i3, i4);
        cells.get(p1).elements.removeFirst();
        Entrance entrance = new Entrance(cells.get(p1));
        cells.get(p1).elements.add(entrance);


        // replace wall with exit
        Position p2 = new Position(i1, i2);
        cells.get(p2).elements.removeFirst();
        Exit exit = new Exit(cells.get(p2));
        cells.get(p2).elements.add(exit);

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
