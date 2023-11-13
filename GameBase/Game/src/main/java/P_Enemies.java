//import java.util.ArrayList;
//import java.util.LinkedList;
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
        this.spawn(grid2);
    }


    long time = System.currentTimeMillis();
    long time2 = System.currentTimeMillis();
    void enemiesMove(P_Player player, P_Grid grid2){

        if (System.currentTimeMillis()-time >= 800 )
        {
            time = System.currentTimeMillis();
            if (player.getXPos()[0] - xpos > 0 && grid2.getGrid()[xpos + 1][ypos] != 'w')
                xpos += 1;
            else if (player.getXPos()[0] - xpos < 0 && grid2.getGrid()[xpos - 1][ypos] != 'w')
                xpos -= 1;
            else if (player.getYPos()[0] - ypos > 0 && grid2.getGrid()[xpos][ypos + 1] != 'w')
                ypos += 1;
            else if (player.getYPos()[0] - ypos < 0 && grid2.getGrid()[xpos][ypos - 1] != 'w')   
                ypos -= 1;
        }
        if (System.currentTimeMillis()-time2 >= 1200 )
        {
            time2 = System.currentTimeMillis();
            if (grid2.getGrid()[xpos + 1][ypos] != 'w' && rn.nextInt(9) > 4)
                xpos += 1;
            if (grid2.getGrid()[xpos - 1][ypos] != 'w' && rn.nextInt(9) < 4)
                xpos -= 1;
            if (grid2.getGrid()[xpos][ypos + 1] != 'w' && rn.nextInt(9) < 4)
                ypos += 1;
            if (grid2.getGrid()[xpos][ypos - 1] != 'w' && rn.nextInt(9) > 4)
                ypos -= 1;
        }
    }

    void spawn(P_Grid grid2){

        xpos = rn.nextInt(15)+5;
        ypos = rn.nextInt(15)+5;
        if (grid2.getGrid()[xpos][ypos] == 'w')
            spawn(grid2);




    }



}
    