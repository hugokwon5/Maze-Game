package reward;

/**
 * The abstract Reward class represents the various types of rewards in the game.
 */
public abstract class Reward {
    protected int scoreValue; // The score value of the reward.
    protected boolean isCollected; // Tracks if the reward has been collected.
    protected Position position;
    /**
     * Constructor for the Reward class.
     *
     * @param scoreValue The value the reward adds to the player's score.
     * @param position   The position of the punishment.
     */
    public Reward(int scoreValue, Position position) {
        this.scoreValue = scoreValue;
        this.isCollected = false;
        this.position = new Position(position.x(), position.y());
    }

    /**
     * Retrieves the x-coordinate of the reward.
     *
     * @return The x-coordinate.
     */
    public int getX() {
        return position.x();
    }

    /**
     * Retrieves the y-coordinate of the reward.
     *
     * @return The y-coordinate.
     */
    public int getY() {
        return position.y();
    }

    /**
     * Defines the action of collecting the reward.
     */
    public void collect(){
        this.isCollected = true;
    }

    /**
     * Retrieves the score value of the reward.
     *
     * @return The score value of the reward.
     */
    public int getScoreValue() {
        return scoreValue;
    }

    /**
     * Checks if the reward has been collected.
     *
     * @return True if the reward has been collected, false otherwise.
     */
    public boolean isCollected() {
        return isCollected;
    }
}