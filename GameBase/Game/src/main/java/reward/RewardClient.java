package reward;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RewardClient {
    private static RewardClient instance = null;
    private final int mapSize;
    private final List<Reward> rewards;
    Random random;

    float bonusRewardChance = 0.1f;
    float rewardChance = 0.33f;

    private RewardClient(int mapSize) {
        this.mapSize = mapSize;
        this.rewards = new ArrayList<>();
        random = new Random();
    }

    public static RewardClient getInstance(int mapSize) {
        if (instance == null) {
            instance = new RewardClient(mapSize);
        }
        return instance;
    }

    public List<Reward> getRewards() {
        return rewards;
    }

    // Method to generate rewards to a shadow-board.
    public void generateRewards() {
        for (int i = 0; i < 10; i++) {
            int x = random.nextInt(mapSize);
            int y = random.nextInt(mapSize);

            // Choose reward type randomly or based on some criteria
            String type = random.nextBoolean() ? "Regular" : "Bonus";
            int scoreValue = type.equals("Regular") ? 10 : 50; // TODO: Change Values

            rewards.add(RewardFactory.createReward(type, scoreValue, x, y));
        }
    }

    public int collectReward(int x, int y) {
        if (x < 0 || y < 0 || x >= mapSize || y >= mapSize) {
            return 0; // Invalid coordinates
        }

        Reward rewardAtPosition = getRewardAt(x, y);

        if (rewardAtPosition != null) {
            int score = rewardAtPosition.getScoreValue();
            removeRewardAt(x, y); // Remove the reward from the board
            return score;
        }

        return 0;
    }

    public Reward getRewardAt(int x, int y) {
        for (Reward reward : rewards) {
            if (reward.getX() == x && reward.getY() == y) {
                return reward;
            }
        }
        return null;
    }

    private void removeRewardAt(int x, int y) {
        Reward rewardAt = getRewardAt(x, y);
        rewards.remove(rewardAt);
        System.out.println("removed");
    }
}
