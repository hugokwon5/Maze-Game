package reward;

/**
 * The BonusReward class represents the special bonus rewards in the game.
 */
public class BonusReward extends Reward {

    /**
     * Constructor for the BonusReward class.
     *
     * @param scoreValue The score value associated with this reward.
     * @param position   The position of the punishment.
     */
    public BonusReward(int scoreValue, Position position) {
        super(scoreValue, position);
    }
}
