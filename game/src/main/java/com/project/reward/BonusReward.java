package com.project.reward;

import com.project.board.Cell;

public class BonusReward extends Reward {
    /**
     * The time until the bonus reward expires.
     */
    public long expirationTime;

    /**
     * Constructs a new BonusReward at the specified location.
     *
     * @param location The cell where the bonus reward is located.
     */
    public BonusReward(Cell location){
        super(location);
    }

    public void collect(){

    }

    /**
     * Checks whether the bonus reward has expired.
     *
     * @return true if the bonus reward has expired, false otherwise.
     */
    public boolean isExpired(){

        return true;
    }
    
}
