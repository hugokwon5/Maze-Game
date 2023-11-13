import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Random;

public class P_Enemies {
    public int health;
    public int xpos;
    public int ypos;
    private Random rn = new Random();
    public P_Enemies(){
        health = 1;
        xpos = 2;
        ypos = 2;
    }

    public P_Enemies(int hp, P_Grid grid2){
        health = hp;
        xpos = x;
        ypos = y;
    }
    void enemiesMove(P_Grid grid, P_Player player){
        int current_Position = ypos*grid.mapsize + xpos;
        int player_Position = player.ypos[0]*grid.mapsize + player.xpos[0]; 
        int nextposition = BFS(grid.graph, grid.number_of_verties, current_Position, player_Position); // should return the next move

        // set xpos to new
        xpos = nextposition % grid.mapsize;
        
        // set ypos to new
        ypos = nextposition / grid.mapsize;
        
        // check to see if player is there or if flames are there.

        // if player is there end the game.

        // if flames are there take damage.
    }
    int BFS(ArrayList<ArrayList<Integer>> graph, int number_of_verties, int source, int destination){

        int prev[] = new int[number_of_verties];

        LinkedList<Integer> queue = new LinkedList<>();
        queue.add(source);
        
        boolean visited[] = new boolean[number_of_verties];
        for(int i = 0; i < number_of_verties; i++){
            visited[i] = false;
        }
        if (System.currentTimeMillis()-time2 >= 600 )
        {
            time2 = System.currentTimeMillis();
            if (grid2.grid[xpos + 1][ypos] != 'w' && rn.nextInt(9) > 4)
                xpos += 1;
            if (grid2.grid[xpos - 1][ypos] != 'w' && rn.nextInt(9) < 4)
                xpos -= 1;
            if (grid2.grid[xpos][ypos + 1] != 'w' && rn.nextInt(9) < 4)
                ypos += 1;
            if (grid2.grid[xpos][ypos - 1] != 'w' && rn.nextInt(9) > 4)
                ypos -= 1;
        }
    }

    void spawn(P_Grid grid2){

        xpos = rn.nextInt(15)+5;
        ypos = rn.nextInt(15)+5;
        if (grid2.grid[xpos][ypos] == 'w')
            spawn(grid2);




    }



}
    