package com.project.reward;

import com.project.board.Cell;

public class GeneralRewardFactory extends RewardFactory{
    /**
     * Creates a general reward at the specified location.
     *
     * @param location The cell where the general reward should be created.
     * @return A new GeneralReward object at the specified location.
     */
    public Reward createReward(Cell location){
        return new Reward(location);
    }
    
}
