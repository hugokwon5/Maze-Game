package reward;

import board.Cell;

public class RewardFactory {

  public static Reward createReward(String type, int scoreValue) {
    switch (type) {
      case "Regular":
        return new GeneralReward(scoreValue);
      case "Bonus":
        return new BonusReward(scoreValue);
      default:
        throw new IllegalArgumentException("Unknown reward type: " + type);
    }
  }
}
