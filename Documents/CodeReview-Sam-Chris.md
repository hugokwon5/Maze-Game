Group 15 — Sam Nygard, Chris Gutwin
- - -

## Code Duplication with X/Y Parameters
### Fix Commit Reference: 4a39e490

When passing the x/y values to various methods in `RewardClient.java`, this could be refactored into a Position data class. This way, we're writing less duplicate code and keeping everything within its own defined data class.

To fix this, a Record, `Position.java` was created to be passed in place of x/y coordinates, minimizing the arguments, duplication, and improving readability. Updates had to be made to Javadoc and test files to use the new record system.


## Code Duplication of Generation Methods in Abstract Class
### Fix Commit Reference: 94dd7655

Concrete implementations of the abstract class `Reward.java` would all implement their own generation method. This was defined as abstract, yet all the implementations were identical.

Methods from `BonusReward.java`, `GeneralReward.java`, and `Punishment.java` were pulled up to the parent class. The abstract method was made non-abstract.


## Unnecessary If Statements for Cell Type Checking
### Fix Commit Reference: 8793e3e

Within `P_Player.java`, the `interact_with_reward()` method checks if the cell is of certain types, then refines that into each of the types. A cell can't be more than one type for the rewards, and all the if statements are run regardless.

This can be refactored into a switch statement, which will break out of each case.


## Change hard coded for loop to a descriptive variable
### Fix Commit Reference: a80b05e

Within RewardClient.java, the generateRewards() method had a hard coded number to interate through the loop, I changed it to be a descriptive variable number_of_rewards.

## Removed code that wasn't needed
### Fix Commit Reference: a80b05e

Within P_Game.java, the drawPlayer() method had code from when we were using retangles instead of sprites so there was a line that was missed to delete.


## Removed unused code and variables
### Fix Commit Reference: 008f55d

Within P_Enemies.java, deleted variable time2 because it was no longer needed because the pathing now worked using BSF.

Within Reward.java, the generate(char[][] grid) method was going to be used to generate Rewards to the gameboard, but we didn't end up using it instead generated a fixed amount per level at the start when the map is generated.

Within RewardClient.java, delete variable rewardChance because we changed from generating regular rewards based on a floating point to it being the base case while punishments and bonus rewards are the random chance based on a floating point.