package reward;

/**
 * The Punishment class represents the negative rewards in the game.
 */
public class Punishment extends Reward {

    /**
     * Constructor for the Punishment class.
     *
     * @param scoreValue The negative score value imposed by the punishment.
     * @param x          The x-coordinate of the punishment's position.
     * @param y          The y-coordinate of the punishment's position.
     */
    public Punishment(int scoreValue, int x, int y) {
        super(scoreValue, x, y);
    }

    /**
     * Handles the action of collecting the punishment.
     * Marks the punishment as collected.
     */
    @Override
    public void collect() {
        this.isCollected = true;
    }

    /**
     * Generates the punishment on the game grid.
     *
     * @param grid The 2D character grid representing the game map.
     */
    @Override
    public void generate(char[][] grid) {
        int x = random.nextInt(15)+5;
            int y = random.nextInt(15)+5;
            if (grid[x][y] == 'w')
            generate(grid); // Re-generates the punishment if the position is a wall ('w')
    }
    
}
