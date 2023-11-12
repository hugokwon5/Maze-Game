package reward;

public class BonusReward extends Reward {

    public BonusReward(int scoreValue) {
        super(scoreValue);
    }

    @Override
    public void collect() {
        this.isCollected = true;
    }

    @Override
    public void generate(char[][] grid) {

    }
}
