import processing.core.PApplet;
import processing.core.PFont;
import reward.RewardClient;

import java.util.ArrayList;
import java.util.Random;

/**
 * The P_Game class represents the game and its functionalities.
 */
public class P_Game extends PApplet {
    int mapsize = 20;
    P_Grid grid2 = new P_Grid(mapsize);
    RewardClient rewardClient = RewardClient.getInstance(mapsize);
    P_Player player = new P_Player();

    int released = 1; // Used as a boolean to control key releases
    int gameStarted = 0; // Used as a boolean variable to determine whether the game has started
    int gamePaused = 0; // Used as a boolean to determine if the game is paused
    int levelOver = 0; // Used as a boolean to see if the level is completed
    int gameOver = 0; // Used as a boolean to see if the game is over
    Random rn = new Random();
    int enemie_HP = 1;
    int initial_number_of_enemies = 4;
    int current_number_of_enemies = initial_number_of_enemies; // The default number of enemies
    ArrayList<P_Enemies> enemies = new ArrayList<P_Enemies>(); // Stores all the enemies in one data structure
    int time = millis();
    
    /**
     * Sets the size of the game window.
     */
    public void settings() {
        size(800, 800);
        
        
        
    }

    /**
     * Sets up the enemies for the game at the start.
     */
    public void setup() {
        surface.setLocation(0, 0);
        for (int i = 0; i < initial_number_of_enemies; i++) {
            enemies.add(new P_Enemies(enemie_HP, grid2));
        }

    }
    
    /**
     * Renders the game elements on the screen.
     * Loops the game until it is finished
     */
    public void draw() {
        
        background(0);
        noStroke();

        if (gameStarted == 0) {
            // Used for title text
            PFont titleFont;
            titleFont = createFont("Comic Sans MS", 80);
            textFont(titleFont);
            text("GAME TITLE", 40, (float) (3.65 * (width / mapsize)));

            // Used to format non-title text
            PFont myFont;
            myFont = createFont("Arial Black", 32);
            textFont(myFont);

            text("PRESS 1 TO START GAME", 40, (float) (6.65 * (width / mapsize)));
            if (key == '1')
                gameStarted++;
            text("PRESS 2 TO EXIT PROGRAM", 40, (float) (8.65 * (width / mapsize)));
            if (key == '2')
                exit();
        } else {
            if (gamePaused == 0 && levelOver == 0 && gameOver == 0) {
                //MAP___________________________________
                for (int i = 0; i < mapsize; i++) {
                    for (int j = 0; j < mapsize; j++) {
                        if (grid2.getGrid()[i][j] == 'w')
                            fill(89, 51, 37);
                        if (grid2.getGrid()[i][j] == 'p')
                            fill(212, 194, 193);
                        if (grid2.getGrid()[i][j] == 'm')
                            fill(163 - 100, 124 - 100, 110 - 100);
                        if (grid2.getGrid()[i][j] == 'e')
                            fill(0, 0, 0); // Blue color for exit
                        if (grid2.getGrid()[i][j] == 'r') {
                            fill(0, 255, 0); // Green color for regular rewards
                        }
                        if (grid2.getGrid()[i][j] == 'b') {
                            fill(255, 215, 0); // Gold color for bonus rewards
                        }
                        if (grid2.getGrid()[i][j] == 'u') {
                            fill(255, 0, 255); // pink color for punishment
                        }
                        rect(i * width / mapsize, j * width / mapsize, width / mapsize, width / mapsize);
                    }
                }

                //PLAYER___________________________________

                for (int i = 1; i < 8; i++) {
                    fill(255 - i * 8, 126 - i * 8, 34);
                    rect(player.getXPos()[i] * width / mapsize, player.getYPos()[i] * width / mapsize, width / mapsize, width / mapsize);
                }
                fill(255, 186, 64);
                rect(player.getXPos()[0] * width / mapsize, player.getYPos()[0] * width / mapsize, width / mapsize, width / mapsize);

                player.movePlayer(keyPressed, key, grid2);

                textSize(20);
                fill(255);
                text("POINTS: " + player.getScore(), 40, (float) (0.65 * (width / mapsize)));
                text("TIME: " + millis(), 200, (float) (0.65 * (width / mapsize)));
                text("PRESS P TO VIEW CONTROLS", 400, (float) (0.65 * (width / mapsize)));

                // ENEMIES__________________________________
                for (int i = 0; i < current_number_of_enemies; i++) {
                    fill(i*10, i*20, 180+i*20);
                    rect(enemies.get(i).xpos * width / mapsize, enemies.get(i).ypos * width / mapsize, width / mapsize, width / mapsize);
                    
                    boolean flag = enemies.get(i).enemiesMove(player, grid2);
                    if(!flag){
                        enemies.remove(i);
                        current_number_of_enemies--;
                        for(int j = i; j < current_number_of_enemies; j++){
                            enemies.add(j, enemies.get(j+1));
                        }
                    }
                    
                }

//                PImage photo;
//                photo = loadImage("Phase1UML-1.png");
//                image(photo, 0, 0);
            }
            // Called if the level is completed 
            if (levelOver == 1) {
                fill(0);
                rect(0, 0, width, height);
                fill(255);
                resetPlayer();
                text("SCORE: " + player.getScore(), 40, (float) (3.65 * (width / mapsize)));
                text("PRESS 1 TO START NEW LEVEL", 40, (float) (6.65 * (width / mapsize)));
                if (key == '1') {
                    grid2 = new P_Grid(mapsize);
                    resetEnemies();
                    levelOver = 0;
                }
                text("PRESS 2 TO EXIT PROGRAM", 40, (float) (8.65 * (width / mapsize)));
                if (key == '2')
                    exit();
            }
            // Called if the player loses the game
            if (gameOver == 1) {
                fill(0);
                rect(0, 0, width, height);
                fill(255);
                text("GAME OVER!", 40, (float) (3.65 * (width / mapsize)));
                text("SCORE: " + player.getScore(), 40, (float) (4.65 * (width / mapsize)));
                text("PRESS 1 TO PLAY AGAIN", 40, (float) (6.65 * (width / mapsize)));
                text("PRESS 2 TO EXIT PROGRAM", 40, (float) (8.65 * (width / mapsize)));
                if (key == '1') {
                    player.setScore(0);
                    grid2 = new P_Grid(mapsize);
                    resetPlayer();
                    resetEnemies();
                    gameOver = 0;
                }
                if (key == '2') {
                    exit();
                }
            }
            // Called if the player pauses the game
            if (gamePaused == 1) {
                fill(0);
                rect(0, 0, width, height);
                fill(255);
                text("PRESS R TO RESUME GAME", 40, (float) (6.65 * (width / mapsize)));
                text("CONTROLS:", 40, (float) (7.65 * (width / mapsize)));
                text("W --> MOVE UP", 80, (float) (8.65 * (width / mapsize)));
                text("S --> MOVE DOWN", 80, (float) (9.65 * (width / mapsize)));
                text("A --> MOVE LEFT", 80, (float) (10.65 * (width / mapsize)));
                text("D --> MOVE RIGHT", 80, (float) (11.65 * (width / mapsize)));
                text("2 --> TO EXIT PROGRAM", 80, (float) (12.65 * (width / mapsize)));
                if (key == 'r') {
                    gamePaused = 0;
                }
            }
            // Checks if the player picked up all the rewards
            if (player.getRewards() < grid2.getNumRewards())
                grid2.setGrid(mapsize-2, mapsize-1, 'w');
            else
                grid2.setGrid(mapsize-2, mapsize-1, 'e');
            // Resumes from being paused
            if (key == 'p')
                gamePaused = 1;
            // Ends the level if the player reaches the exit
            if (grid2.getGrid()[player.getXPos()[0]][player.getYPos()[0]] == 'e')
                levelOver = 1;
            // Loses the game if the player's score is less than zero
            if (player.getScore() < 0) 
                gameOver = 1;
            // Loses the game if the player's caught by an enemy
            for (int i = 0; i < current_number_of_enemies; i++) {
                if ((player.getXPos()[0] == enemies.get(i).xpos) && (player.getYPos()[0] == enemies.get(i).ypos))
                    gameOver = 1;
                }
            // Exits the game
            if (key == '2')
                exit();
        }
    }

    /**
     * Resets the player's position and score.
     */
    private void resetPlayer() {
        int temp = player.getScore();
        player = new P_Player();
        player.setScore(temp);
    }

    /**
     * Resets the enemies in the game.
     */
    private void resetEnemies() {
        enemies.clear();
        initial_number_of_enemies++;
        for (int i = 0; i < initial_number_of_enemies; i++) {
            enemies.add(new P_Enemies(enemie_HP, grid2));
        }
    }

    /**
     * Overridden keyPressed method to handle key releases.
     */
    @Override
    public void keyPressed() {
        super.keyReleased();
        if (player.keyRel == 0) {
            player.keyRel = 1;

        } else {
            player.keyRel = 0;
        }
    }
}
