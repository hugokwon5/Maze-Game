package reward;

public class BonusReward extends Reward {

    public BonusReward(int scoreValue, int x, int y) {
        super(scoreValue, x, y);
    }

    @Override
    public void collect() {
        this.isCollected = true;
    }

    @Override
    public void generate(char[][] grid) {

    }
}
