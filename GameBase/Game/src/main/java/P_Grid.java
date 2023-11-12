import java.util.Random;
import java.util.ArrayList;

public class P_Grid {
    public char[][] grid;
    Random rn = new Random();
    int mapsize = 20;
    float bonusRewardChance = 0.1f;
    float rewardChance = 0.33f;
    ArrayList<ArrayList<Integer>> graph;
    int number_of_vertices = 20*20; // Could do mapsize*mapsize?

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
                        ||  (j == mapsize - 1)
                )
                    grid[i][j] = 'w';
                else
                    grid[i][j] = 'p';
                if (j == 0)
                    grid[i][j] = 'm';
            }
        }
        // grid[mapsize-1][mapsize-1] = 'e';
        // Need to create exit/end

        //set up random walls and rewards
        for (int i = 1; i < mapsize-1; i++) {
            for (int j = 2; j < mapsize-1; j++) {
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

        /*for (int i = 1; i < mapsize-1; i++) {
            for (int j = 2; j < mapsize-1; j++) {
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
        graph = new ArrayList<ArrayList<Integer>>(number_of_vertices);

        for(int i = 0; i < number_of_vertices; i++){
            graph.add(new ArrayList<Integer>());
        }

        for (int i = 0; i < mapsize; i++) {
            for (int j = 0; j < mapsize; j++) {
                int count = 0;
                if(grid[i][j] == 'p'){  // if it is a path check if it is adjacent

                    if(grid[i+1][j] == 'p'){ // if there is a path to the right
                        graph.get(count).add(count + 1);
                    }
                    if(grid[i-1][j]=='p'){  // if there is a path to the left
                        graph.get(count).add(count - 1);
                    }
                    if(grid[i][j+1] == 'p'){    // if there is a path to the below
                        graph.get(count).add(count + mapsize);
                    }
                    if(grid[i][j-1] == 'p'){    // if there is a path to the above
                        graph.get(count).add(count - mapsize);
                    }
                }
                count++;
            }
        }
    }
}
