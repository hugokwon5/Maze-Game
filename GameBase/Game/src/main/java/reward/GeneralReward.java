package reward;

/**
 * The GeneralReward class represents the regular positive rewards in the game.
 */
public class GeneralReward extends Reward {

    /**
     * Constructor for the GeneralReward class.
     *
     * @param scoreValue The score value associated with this reward.
     * @param position   The position of the punishment.
     */
    public GeneralReward(int scoreValue, Position position) {
        super(scoreValue, position);
    }

    
}
