import java.util.Random;

/**
 * The P_Enemies class represents enemies in the game, aiming to pursue the player.
 * They move within the game grid and interact with the player and the game grid elements.
 */
public class P_Enemies {
    public int health; // The health of the enemy.
    public int xpos; // The x-coordinate of the enemy's position on the grid.
    public int ypos; // The y-coordinate of the enemy's position on the grid.
    private Random rn = new Random(); // Random number generator for enemy movement.

    /**
     * Default constructor for P_Enemies class.
     * Initializes the enemy's health and default position.
     */
    public P_Enemies(){
        health = 1;
        xpos = 2; // Default x-coordinate of the enemy.
        ypos = 2; // Default y-coordinate of the enemy.
    }

    /**
     * Constructor for P_Enemies class with specified health and initial grid position.
     *
     * @param hp     The health of the enemy.
     * @param grid2  The game grid where the enemy is spawned.
     */
    public P_Enemies(int hp, P_Grid grid2){
        health = hp; // Set the enemy's health.
        this.spawn(grid2); // Spawn the enemy on the grid.
    }

    // Time reference variables for enemy movement.
    long time = System.currentTimeMillis();
    long time2 = System.currentTimeMillis();

    /**
     * Controls the movement behavior of the enemies.
     *
     * @param player  The player object in the game.
     * @param grid2   The game grid where the enemy moves.
     */
    void enemiesMove(P_Player player, P_Grid grid2){

        if (System.currentTimeMillis()-time >= 800 )
        {
            // Moves the enemy towards the player on a valid cell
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
            // Randomly moves the enemy to avoid getting stuck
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


    /**
     * Spawns the enemy at a random valid position on the grid.
     *
     * @param grid2  The game grid where the enemy is spawned.
     */
    void spawn(P_Grid grid2){
        xpos = rn.nextInt(15)+5;
        ypos = rn.nextInt(15)+5;
        if (grid2.getGrid()[xpos][ypos] == 'w')
            spawn(grid2);
    }
}
    