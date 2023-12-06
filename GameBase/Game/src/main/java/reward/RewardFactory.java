package reward;

/**
 * The RewardFactory class creates different types of rewards based on the given type.
 */
public class RewardFactory {
  /**
     * Creates a reward based on the provided type, score value, and coordinates.
     *
     * @param type       The type of the reward to create (Regular, Bonus, or Punishment).
     * @param scoreValue The score value associated with the reward.
     * @param position   The position of the punishment.
     * @return The created reward object based on the given type.
     * @throws IllegalArgumentException if an unknown reward type is provided.
     */
  public static Reward createReward(String type, int scoreValue, Position position) {
    switch (type) {
      case "Regular":
        return new GeneralReward(scoreValue, position);
      case "Bonus":
        return new BonusReward(scoreValue, position);
      case "Punishment":
        return new Punishment(scoreValue, position);
      default:
        throw new IllegalArgumentException("Unknown reward type: " + type);
    }
  }
}
