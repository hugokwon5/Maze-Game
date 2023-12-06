package reward;

/**
 * The Punishment class represents the negative rewards in the game.
 */
public class Punishment extends Reward {

    /**
     * Constructor for the Punishment class.
     *
     * @param scoreValue The negative score value imposed by the punishment.
     * @param position   The position of the punishment.
     */
    public Punishment(int scoreValue, Position position) {
        super(scoreValue, position);
    }
  
 
}
