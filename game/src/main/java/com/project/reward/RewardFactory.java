package com.project.reward;

import com.project.board.Cell;

public class RewardFactory {
  /**
   * Creates a reward at the specified location.
   *
   * @param location The cell where the reward should be created.
   * @return A new Reward object at the specified location.
   */
  public Reward createReward(Cell location) {
    return new Reward(location);
  }
}
