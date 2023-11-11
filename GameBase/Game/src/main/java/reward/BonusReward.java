package reward;

import board.Cell;

public class BonusReward extends Reward {

    public BonusReward(int scoreValue) {
        super(scoreValue);
    }

    @Override
    public void collect() {
        this.isCollected = true;
    }
}
