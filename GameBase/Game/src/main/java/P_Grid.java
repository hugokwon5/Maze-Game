import reward.BonusReward;
import reward.GeneralReward;
import reward.Punishment;
import reward.Reward;
import reward.RewardClient;

import java.util.ArrayList;
import java.util.Random;

public class P_Grid {
    private final RewardClient rewardClient;
    private char[][] grid;
    private Random rn = new Random();
    private int mapsize = 20;
    private ArrayList<ArrayList<Integer>> graph;
    private int number_of_vertices = 20 * 20; // Could do mapsize*mapsize?
    private int number_of_rewards = 0;

    P_Grid() {
        rewardClient = RewardClient.getInstance(mapsize);
        rewardClient.generateRewards();
        grid = makeGrid();
    }

    private void spawnRewards() {
        for (int i = 0; i < mapsize; i++) {
            for (int j = 0; j < mapsize; j++) {
                if (grid[i][j] == 'p') {
                    Reward reward = rewardClient.getRewardAt(i, j);
                    if (reward != null) {
                        //grid[i][j] = (reward instanceof BonusReward) ? 'b' : 'r';
                        if(reward instanceof BonusReward){
                            grid[i][j] = 'b';
                        }
                        if(reward instanceof Punishment){
                            grid[i][j] = 'u';
                        }
                        if (reward instanceof GeneralReward){
                            grid[i][j] = 'r';
                            number_of_rewards++;
                        }
                    }
                }
            }
        }
    }

    public char[][] makeGrid() {
        grid = new char[mapsize][mapsize];
        //set up boarder
        for (int i = 0; i < mapsize; i++) {
            for (int j = 0; j < mapsize; j++) {
                if ((i == 0)
                        || (i == mapsize - 1)
                        || (j == 1)
                        || (j == mapsize - 1)
                )
                    grid[i][j] = 'w';
                else
                    grid[i][j] = 'p';
                if (j == 0)
                    grid[i][j] = 'm';
            }
        }
        grid[mapsize - 2][mapsize - 1] = 'e';
        // Need to create exit/end

        //set up random walls and rewards
        for (int i = 1; i < mapsize - 2; i++) {
            for (int j = 2; j < mapsize - 1; j++) {
                if (!(i == 1 && j == 2)) { //MAKE INITIAL POSITION CLEAR
                    if (grid[i - 1][j] == 'w') { // one above is a wall
                        if (rn.nextInt(9) + 1 <= 5) {
                            grid[i][j] = 'w';
                        }
                    } else if (!(grid[i - 1][j - 1] == 'w' || grid[i - 1][j + 1] == 'w')) { // walls above on both sides
                        if (rn.nextInt(9) + 1 <= 5) {
                            grid[i][j] = 'w';
                        }
                    }

                }
            }
        }

        createGraph();
        spawnRewards();

        return grid;
    }

    public void createGraph() {
        graph = new ArrayList<ArrayList<Integer>>(number_of_vertices);

        for (int i = 0; i < number_of_vertices; i++) {
            graph.add(new ArrayList<Integer>());
        }

        for (int i = 0; i < mapsize; i++) {
            for (int j = 0; j < mapsize; j++) {
                int count = 0;
                if (grid[i][j] == 'p') {  // if it is a path check if it is adjacent

                    if (grid[i + 1][j] == 'p') { // if there is a path to the right
                        graph.get(count).add(count + 1);
                    }
                    if (grid[i - 1][j] == 'p') {  // if there is a path to the left
                        graph.get(count).add(count - 1);
                    }
                    if (grid[i][j + 1] == 'p') {    // if there is a path to the below
                        graph.get(count).add(count + mapsize);
                    }
                    if (grid[i][j - 1] == 'p') {    // if there is a path to the above
                        graph.get(count).add(count - mapsize);
                    }
                }
                count++;
            }
        }
    }

    int getNumRewards() {
        return number_of_rewards;
    }

    void setNumRewards(int value) {
        number_of_rewards = value;
    }

    int getMapSize() {
        return mapsize;
    }

    void setMapSize(int value) {
        mapsize = value;
    }

    char[][] getGrid() {
        return grid;
    }

    void setGrid(int xpos, int ypos, char value) {
        grid[xpos][ypos] = value;
    }
}
