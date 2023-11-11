package reward;

public abstract class Reward {
    protected int scoreValue;
    protected boolean isCollected;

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
}