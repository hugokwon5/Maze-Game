package reward;

import board.Cell;

public class BonusRewardFactory extends RewardFactory{
    public Reward createReward(Cell location){
        return new Reward(location);
    }
}
