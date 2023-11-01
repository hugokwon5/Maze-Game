package reward;

import board.Cell;

public class GeneralRewardFactory extends RewardFactory{
    public Reward createReward(Cell location){
        return new Reward(location);
    }
    
}
