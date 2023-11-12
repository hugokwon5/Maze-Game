package reward;

import java.util.Random;

public class RewardClient {
    private static RewardClient instance = null;
    private final int mapSize;
    Reward[][] rewards;
    Random random;

    float bonusRewardChance = 0.1f;
    float rewardChance = 0.33f;

    private RewardClient(int mapSize) {
        this.mapSize = mapSize;
        rewards = new Reward[mapSize][mapSize];
        random = new Random();
    }

    public static RewardClient getInstance(int mapSize) {
        if (instance == null) {
            instance = new RewardClient(mapSize);
        }
        return instance;
    }

    // Method to spawn rewards on the board
    public void spawnRewards() {
        int x = random.nextInt(mapSize);
        int y = random.nextInt(mapSize);

        // Choose reward type randomly or based on some criteria
        String type = random.nextBoolean() ? "Regular" : "Bonus";
        int scoreValue = type.equals("Regular") ? 10 : 50; // TODO: Change Values

        rewards[x][y] = RewardFactory.createReward(type, scoreValue);
    }

    public int collectReward(int x, int y) {
        if (x < 0 || y < 0 || x >= mapSize || y >= mapSize) {
            return 0;
        }

        if (rewards[x][y] != null) {
            rewards[x][y].collect();
        }

        return 0;
    }

    public boolean hasReward(int x, int y) {
        return rewards[x][y] != null;
    }

    public Reward getReward(int x, int y) {
        return rewards[x][y];
    }
}
