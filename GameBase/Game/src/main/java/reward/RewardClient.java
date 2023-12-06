package reward;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * The RewardClient class manages rewards and their distribution on the game board.
 */
public class RewardClient {
    private static RewardClient instance = null;
    private final int mapSize;
    private final List<Reward> rewards;
    //private char[][] grid;
    Random random;
    // Used to randomly generate rewards and punishments
    float bonusRewardChance = 0.1f;
    float punishmentChance = 0.4f;
    private int number_of_rewards = 15;

    /**
     * Constructor for the RewardClient class.
     *
     * @param mapSize The size of the game board.
     */
    private RewardClient(int mapSize) {
        this.mapSize = mapSize;
        this.rewards = new ArrayList<>();
        random = new Random();
    }

    /**
     * Retrieves the instance of the RewardClient, creating it if it doesn't exist.
     *
     * @param mapSize The size of the game board.
     * @return The instance of RewardClient.
     */
    public static RewardClient getInstance(int mapSize) {
        if (instance == null) {
            instance = new RewardClient(mapSize);
        }
        return instance;
    }

    /**
     * Retrieves the list of objects on the board.
     *
     * @return The list of objects.
     */
    public List<Reward> getRewards() {
        return rewards;
    }

    /**
     * Generates objects and places them on the game board.
     */
    public void generateRewards() {
        // spawn 'number_of_rewards' reward random chance to be different types.
        for (int i = 0; i < number_of_rewards; i++) {

            int x = random.nextInt(mapSize - 2) + 1;
            int y = random.nextInt(mapSize - 3) + 2;
            while (x == 1 && y == 2) {
                x = random.nextInt(mapSize - 2) + 1;
                y = random.nextInt(mapSize - 3) + 2;
            }
            String type;
            int scoreValue;
            float percent = random.nextFloat();
            if (percent < bonusRewardChance) {
                type = "Bonus";
                scoreValue = 50;
            } else if (percent < punishmentChance) {
                type = "Punishment";
                scoreValue = -5;
            } else {
                type = "Regular";
                scoreValue = 10;
            }
            rewards.add(RewardFactory.createReward(type, scoreValue, new Position(x, y)));
        }
    }

    /**
     * Collects the object at a specific position.
     * Awards the player points based on the reward/punishment
     *
     * @param position The position record.
     * @return The score value of the collected reward.
     */
    public int collectReward(Position position) {
        if (position.x() < 0 || position.y() < 0 || position.x() >= mapSize || position.y() >= mapSize) {
            return 0; // Invalid coordinates
        }

        Reward rewardAtPosition = getRewardAt(position);

        if (rewardAtPosition != null) {
            int score = rewardAtPosition.getScoreValue();
            removeRewardAt(position); // Remove the reward from the board
            return score;
        }

        return 0;
    }

    /**
     * Retrieves the object at a specific position.
     *
     * @param position The position record.
     * @return The reward at the given position or null if no reward is present.
     */
    public Reward getRewardAt(Position position) {
        for (Reward reward : rewards) {
            if (reward.position.x() == position.x() && reward.position.y() == position.y()) {
                return reward;
            }
        }
        return null;
    }

    /**
     * Removes the object at a specific position from the board.
     *
     * @param position The position record.
     */
    protected void removeRewardAt(Position position) {
        Reward rewardAt = getRewardAt(position);
        rewards.remove(rewardAt);
    }

    public void clear() {
        rewards.clear();
    }

    public int getNumRewards() {
        return number_of_rewards;
    }

    public void setNumRewards(int n) {
        number_of_rewards = n;
    }
}
