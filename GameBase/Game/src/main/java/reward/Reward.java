package reward;

//import processing.core.PApplet;

import java.util.Random;

public abstract class Reward {
    protected int scoreValue;
    protected boolean isCollected;
    protected int x, y;
    protected Random random = new Random();

    public Reward(int scoreValue, int x, int y) {
        this.scoreValue = scoreValue;
        this.isCollected = false;
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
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