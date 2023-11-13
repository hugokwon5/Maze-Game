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
    float rewardChance = 0.7f;
    float punishmentChance = 0.5f;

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
        // 10 chances to spawn a reward.
        for (int i = 0; i < 10; i++) {
            int x = random.nextInt(mapSize);
            int y = random.nextInt(mapSize);

            if (random.nextFloat() < rewardChance) {
                String type = random.nextFloat() < bonusRewardChance ? "Bonus" : "Regular";
                int scoreValue = type.equals("Regular") ? 10 : 50;

                rewards.add(RewardFactory.createReward(type, scoreValue, x, y));
            }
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
    }
}
