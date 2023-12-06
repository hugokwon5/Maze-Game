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
