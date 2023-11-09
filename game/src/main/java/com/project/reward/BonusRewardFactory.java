package com.project.reward;

import com.project.board.Cell;

public class BonusRewardFactory extends RewardFactory{
    /**
     * Creates a bonus reward at the specified location.
     *
     * @param location The cell where the bonus reward should be created.
     * @return A new BonusReward object at the specified location.
     */
    public Reward createReward(Cell location){
        return new Reward(location);
    }
}
