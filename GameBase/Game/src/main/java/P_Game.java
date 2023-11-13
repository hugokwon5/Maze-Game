import processing.core.PApplet;
import processing.core.PFont;
import reward.RewardClient;

import java.util.ArrayList;
import java.util.Random;

public class P_Game extends PApplet {
    int mapsize = 20;
    RewardClient rewardClient = RewardClient.getInstance(mapsize);
    P_Grid grid2 = new P_Grid();
    // P_Grid grid2 = new level1();
    P_Player player = new P_Player();

    int xpos = 1; // do we need this now?
    int ypos = 2; // or this since player class tracks it own position?
    int released = 1;
    int gameStarted = 0;
    int gamePaused = 0;
    int levelOver = 0;
    int gameOver = 0;
    Random rn = new Random();
    int number_of_enemies = 4;
    ArrayList<P_Enemies> enemies = new ArrayList<P_Enemies>();

    

    public void settings() {
        size(800, 800);
    }

    public void setup() {

        PFont myFont;
        myFont = createFont("Helvetica", 32);
        textFont(myFont);
        background(0);
        for (int i = 0; i < number_of_enemies; i++) {
            enemies.add(new P_Enemies(1, grid2));
        }

    }

    public void draw() {
        background(0);
        noStroke();

        if (gameStarted == 0) {
            // Messed around with title page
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
                        if (grid2.grid[i][j] == 'w')
                            fill(89, 51, 37);
                        if (grid2.grid[i][j] == 'p')
                            fill(212, 194, 193);
                        if (grid2.grid[i][j] == 'm')
                            fill(163 - 100, 124 - 100, 110 - 100);
                        if (grid2.grid[i][j] == 'e')
                            fill(0, 0, 0); // Blue color for exit
                        if (grid2.grid[i][j] == 'r') {
                            fill(0, 255, 0); // Green color for regular rewards
                        }
                        if (grid2.grid[i][j] == 'b') {
                            fill(255, 215, 0); // Gold color for bonus rewards
                        }
                        if (grid2.grid[i][j] == 'u') {
                            fill(255, 0, 255); // Gold color for punishment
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
                for (int i = 0; i < number_of_enemies; i++) {
                    fill(0, 0, 255);
                    rect(enemies.get(i).xpos * width / mapsize, enemies.get(i).ypos * width / mapsize, width / mapsize, width / mapsize);
                    enemies.get(i).enemiesMove(player, grid2);
                }

//                PImage photo;
//                photo = loadImage("Phase1UML-1.png");
//                image(photo, 0, 0);
            }
            if (levelOver == 1) {
                fill(0);
                rect(0, 0, width, height);
                fill(255);
                resetPlayer();
                resetEnemies();
                text("SCORE: " + player.getScore(), 40, (float) (3.65 * (width / mapsize)));
                text("PRESS 1 TO START NEW LEVEL", 40, (float) (6.65 * (width / mapsize)));
                if (key == '1') {
                    grid2 = new P_Grid();
                    levelOver = 0;
                }
                text("PRESS 2 TO EXIT PROGRAM", 40, (float) (8.65 * (width / mapsize)));
                if (key == '2')
                    exit();
            }
            if (gameOver == 1) {
                fill(0);
                rect(0, 0, width, height);
                fill(255);
                text("GAME OVER!", 40, (float) (3.65 * (width / mapsize)));
                text("SCORE: " + player.getScore(), 40, (float) (4.65 * (width / mapsize)));
                text("PRESS 1 TO PLAY AGAIN", 40, (float) (6.65 * (width / mapsize)));
                resetPlayer();
                resetEnemies();
                if (key == '1') {
                    player.setScore(0);
                    grid2 = new P_Grid();
                    gameOver = 0;
                }
                text("PRESS 2 TO EXIT PROGRAM", 40, (float) (8.65 * (width / mapsize)));
                if (key == '2')
                    exit();
            }
            if (key == 'p') {
                gamePaused++;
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
            }
            if (player.getRewards() < grid2.number_of_rewards)
                grid2.grid[mapsize-2][mapsize-1] = 'w';
            else
                grid2.grid[mapsize-2][mapsize-1] = 'e';
            if (key == 'r')
                gamePaused = 0;
            if (grid2.grid[player.getXPos()[0]][player.getYPos()[0]] == 'e')
                levelOver = 1;
            if (player.getScore() < 0) 
                gameOver = 1;
            for (int i = 0; i < number_of_enemies; i++) {
                if ((player.getXPos()[0] == enemies.get(i).xpos) && (player.getYPos()[0] == enemies.get(i).ypos))
                    gameOver = 1;
                }
            if (key == '2')
                exit();
        }
    }

    public void resetPlayer() {
        int temp = player.getScore();
        player = new P_Player();
        // player.xpos[0] = 1;
        // player.ypos[0] = 2;
        player.setScore(temp);
    }

    public void resetEnemies() {
        enemies.clear();
        for (int i = 0; i < number_of_enemies; i++) {
            enemies.add(new P_Enemies(1, grid2));
        }
    }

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
