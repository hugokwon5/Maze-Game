import java.util.ArrayList;
import java.util.LinkedList;

public class P_Enemies {
    public int health;
    public int xpos;
    public int ypos;

    public P_Enemies(){
        health = 1;
        xpos = 2;
        ypos = 2;
    }

    public P_Enemies(int hp, int x, int y){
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
        visited[source]= true;

        while(!queue.isEmpty()){
            int u = queue.remove();
            ArrayList<Integer> neighbours = graph.get(u);

            for(int i = 0; i <graph.get(u).size(); i++){
                if(visited[neighbours.get(i)] == false){
                    queue.add(neighbours.get(i));
                    visited[neighbours.get(i)] = true;
                    prev[neighbours.get(i)] = u;
                }

                if(graph.get(u).get(i)==destination){
                    int look = prev[neighbours.get(i)];
                    int result = 0;
                    while(!(prev[look] == source)){
                        result = look;
                        look = prev[look];
                    }
                    return result;
                }
            }
            
        }
        return 0;
    }
}
    