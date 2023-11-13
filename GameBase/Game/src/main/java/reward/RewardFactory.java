package reward;



public class RewardFactory {
  public static Reward createReward(String type, int scoreValue, int x, int y) {
    switch (type) {
      case "Regular":
        return new GeneralReward(scoreValue, x, y);
      case "Bonus":
        return new BonusReward(scoreValue, x, y);
      case "Punishment":
        return new Punishment(scoreValue, x, y);
      default:
        throw new IllegalArgumentException("Unknown reward type: " + type);
    }
  }
}
