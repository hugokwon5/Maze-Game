package com.project.reward;


import com.project.board.Cell;
import com.project.boardElements.BoardElement;

public class Reward implements BoardElement{
    public int rewardAmount;
    public boolean collected;
    public Cell location;

    /**
     * Constructs a new Reward object at the specified location.
     *
     * @param location The cell where the reward is located.
     */
    public Reward(Cell location){
        
    }

    /**
     * Gets the reward amount.
     *
     * @return The reward amount.
     */
    public int getRewardAmount(){

        return rewardAmount;
    }

    /**
     * Checks whether the reward has been collected.
     *
     * @return true if the reward has been collected, false otherwise.
     */
    public boolean isCollected(){
        return true;
    }

    /**
     * Collects the reward and updates its collected status.
     */
    public void collect() {

    }
    
    /**
     * print function to show in terminal
     */
    public String printme(){
        return "R";
    }
}
