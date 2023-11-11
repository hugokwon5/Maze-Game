package reward;

import board.Cell;

public class GeneralReward extends Reward {

    public GeneralReward(int scoreValue) {
        super(scoreValue);
    }

    @Override
    public void collect() {
        this.isCollected = true;
        // Additional logic for regular reward
    }
}
