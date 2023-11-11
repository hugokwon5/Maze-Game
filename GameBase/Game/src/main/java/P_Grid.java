import java.util.Random;

public class P_Grid {
    public char[][] grid;
    Random rn = new Random();
    int mapsize = 20;
    float bonusRewardChance = 0.1f;
    float rewardChance = 0.33f;

    P_Grid() {

        grid = makeGrid();

    }

    public char[][] makeGrid() {
        grid = new char[mapsize][mapsize];
        for (int i = 0; i < mapsize; i++) {
            for (int j = 0; j < mapsize; j++) {
                if ((rn.nextInt(10 - 1 + 1) + 1 % 5 > 7)
                        || (i == 0)
                        || (i == mapsize - 1)
                        || (j == 1)
                        || (j > mapsize - 2)
                        && !(i == 1 && j == 2) //MAKE INITIAL POSITION CLEAR
                )
                    grid[i][j] = 'w';
                else
                    grid[i][j] = 'p';
                if (j == 0)
                    grid[i][j] = 'm';

                if (grid[i][j] == 'p') { // Check if the cell is a path
                    if (rn.nextFloat() < rewardChance) {
                        if (rn.nextFloat() < bonusRewardChance) {
                            grid[i][j] = 'b'; // Place a bonus reward
                        } else {
                            grid[i][j] = 'r'; // Place a regular reward
                        }
                    }
                }

            }
        }
        return grid;
    }

}
