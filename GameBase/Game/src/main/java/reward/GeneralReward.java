package reward;

//import processing.core.PApplet;

public class GeneralReward extends Reward {

    public GeneralReward(int scoreValue, int x, int y) {
        super(scoreValue, x, y);
    }

    @Override
    public void collect() {
        this.isCollected = true;
    }

    @Override
    public void generate(char[][] grid) {
            int x = random.nextInt(15)+5;
            int y = random.nextInt(15)+5;
            if (grid[x][y] == 'w')
                generate(grid);
    }
}
