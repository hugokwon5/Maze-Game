package reward;

import java.util.Random;

public abstract class Reward {
    protected int scoreValue;
    protected boolean isCollected;
    protected Random random = new Random();

    public Reward(int scoreValue) {
        this.scoreValue = scoreValue;
        this.isCollected = false;
    }

    public abstract void collect();

    public int getScoreValue() {
        return scoreValue;
    }

    public boolean isCollected() {
        return isCollected;
    }

    public abstract void generate(char[][] grid);
}