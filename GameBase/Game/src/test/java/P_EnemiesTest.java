import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class P_EnemiesTest {
    
    @Test
    void Test_Spawn_Away_From_Player() {
        int mapsize = 10;
        P_Grid grid = new P_Grid(mapsize);
        P_Enemies enemy = new P_Enemies(1, grid);
        Boolean enemyClose = false;

        if(enemy.getXPos() < 4 || enemy.getYPos() < 4) {
            enemyClose = true;
        }

        assertFalse(enemyClose);
    }

    // @Test
    // void Test_Losing_Health() {
    //     int mapsize = 10;
    //     P_Grid grid = new P_Grid(mapsize);
    //     P_Enemies enemy = new P_Enemies(10, grid);
    //     P_Player player = new P_Player();

    //     grid.setGrid(player.getXPos()[0]+1,player.getYPos()[0],'r');
    //     grid.setGrid(player.getXPos()[0]-1,player.getYPos()[0],'r');
    //     grid.setGrid(player.getXPos()[0],player.getYPos()[0]+1,'r');
    //     grid.setGrid(player.getXPos()[0],player.getYPos()[0]-1,'r');
    //     player.keyRel =1;
    //     player.movePlayer(true,'d',grid);

    //     enemy.

    // }
    
}
