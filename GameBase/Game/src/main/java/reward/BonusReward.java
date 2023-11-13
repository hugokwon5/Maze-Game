package reward;

/**
 * The BonusReward class represents the special bonus rewards in the game.
 */
public class BonusReward extends Reward {

    /**
     * Constructor for the BonusReward class.
     *
     * @param scoreValue The score value associated with this reward.
     * @param x          The x-coordinate of the reward's position.
     * @param y          The y-coordinate of the reward's position.
     */
    public BonusReward(int scoreValue, int x, int y) {
        super(scoreValue, x, y);
    }

    /**
     * Handles the action of collecting the bonus reward.
     * Marks the reward as collected.
     */
    @Override
    public void collect() {
        this.isCollected = true;
    }

    /**
     * Generates the bonus reward on the game grid.
     *
     * @param grid The 2D character grid representing the game map.
     */
    @Override
    public void generate(char[][] grid) {
        int x = random.nextInt(15)+5;
        int y = random.nextInt(15)+5;
        if (grid[x][y] == 'w')
            generate(grid);
    }
}
