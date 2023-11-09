package com.project;

import com.project.reward.Punishment;
import com.project.reward.Reward;

public class State{
    /**
     * The current points obtained.
     */
    public int points;
    /**
     * The rewards collected.
     */
    public Reward rewards;
    /**
     * The punishments in the game.
     */
    public Punishment punshiments;
    /**
     * Timer to track time in the game.
     */
    public long timer;

    public State(){
        points = 0;
        timer = 0;
    }

    /**
     * Sets the reward for the state.
     *
     * @param r The reward to be set.
     */
    public void setReward(Reward r){

    }

    /**
     * Sets the punishment for the state
     *
     * @param p The punishment to be set.
     */
    public void setPunishment(Punishment p){

    }

    /**
     * Removes the applied punishment from the state.
     */
    public void removePunishment(){

    }


}