import java.util.Random;

public class P_Grid {
    public char[][] grid;
    Random rn = new Random();
    int mapsize = 20;
    float bonusRewardChance = 0.1f;
    float rewardChance = 0.33f;
    boolean[][] graph;

    P_Grid() {

        grid = makeGrid();

    }

    public char[][] makeGrid() {
        grid = new char[mapsize][mapsize];
        //set up boarder
        for (int i = 0; i < mapsize; i++) {
            for (int j = 0; j < mapsize; j++) {
                if (        (i == 0)
                        ||  (i == mapsize - 1)
                        ||  (j == 1)
                        ||  (j > mapsize - 2)
                )
                    grid[i][j] = 'w';
                else
                    grid[i][j] = 'p';
                if (j == 0)
                    grid[i][j] = 'm';
            }
        }
        //set up random walls and rewards
        for (int i = 1; i < mapsize; i++) {
            for (int j = 2; j < mapsize; j++) {
                if(!(i == 1 && j == 2)){ //MAKE INITIAL POSITION CLEAR
                    if(grid[i-1][j] == 'w'){ // one above is a wall
                        if(rn.nextInt(9)+1<=5){
                           grid[i][j] = 'w';
                        }
                    }
                    else if(!(grid[i-1][j-1] == 'w' ||grid[i-1][j+1] == 'w')){ // walls above on both sides
                        if(rn.nextInt(9)+1<=5){
                            grid[i][j] = 'w';
                        }
                    }

                }
            }
        }

        createGraph();
        
        /*for (int i = 1; i < mapsize; i++) {
            for (int j = 2; j < mapsize; j++) {
                // place rewards
                if ((grid[i][j] == 'p')) { // Check if the cell is a path
                    if (rn.nextFloat() < rewardChance) {
                        if (rn.nextFloat() < bonusRewardChance) {
                            grid[i][j] = 'b'; // Place a bonus reward
                        } else {
                            grid[i][j] = 'r'; // Place a regular reward
                        }
                    }
                }

            }
        }*/
        return grid;
    }
    private void createGraph(){

    }
}
