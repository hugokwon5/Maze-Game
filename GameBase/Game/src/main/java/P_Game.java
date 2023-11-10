import processing.core.*;
import processing.pdf.*;

import java.util.Random;
import java.util.random.*;

public class P_Game extends PApplet {
    public char[][] makeGrid(){
        grid = new char[mapsize][mapsize];
        for (int i = 0; i < mapsize; i++) {
            for (int j = 0; j < mapsize; j++) {
                if ((rn.nextInt(10 - 1 + 1) + 1 % 5 > 7)
                        || (i==0)
                        || (i==mapsize-1)
                        || (j==1)
                        || (j>mapsize-2)
                        && !(i == 1 && j == 2) //MAKE INITIAL POSITION CLEAR
                )
                    grid[i][j] = 'w';
                else
                    grid[i][j] = 'p';
                if(j == 0)
                    grid[i][j] = 'm';
            }
        }
        return grid;
    }

    public void settings(){size(800,800);}

    char[][] grid;
    P_Grid grid2 = new P_Grid();
    public void setup(){

        PFont myFont;
        myFont = createFont("Helvetica", 32);
        textFont(myFont);



        grid = makeGrid();
        background(0);

    }
    int mapsize = 20;
    int xpos = 1;
    int ypos = 2;
    int released = 1;
    int gameStarted = 0;
    int gamePaused = 0;
    Random rn = new Random();



    public void draw(){
        background(0);
        noStroke();

        if(gameStarted == 0){
            text("PRESS 1 TO START GAME", 40, (float)(6.65*(width / mapsize)));
            if (key == '1')
                gameStarted++;
            text("PRESS 2 TO EXIT PROGRAM", 40, (float)(8.65*(width / mapsize)));
            if (key == '2')
                exit();
        }
        else {
            if (gamePaused == 0){
                //MAP___________________________________
                for (int i = 0; i < mapsize; i++) {
                    for (int j = 0; j < mapsize; j++) {
                        if (grid2.grid[i][j] == 'w')
                            fill(89, 51, 37);
                        if (grid2.grid[i][j] == 'p')
                            fill(212, 194, 193);
                        if (grid2.grid[i][j] == 'm')
                            fill(163 - 100, 124 - 100, 110 - 100);
                        rect(i * width / mapsize, j * width / mapsize, width / mapsize, width / mapsize);
                    }
                }

                //PLAYER___________________________________
                fill(241, 156, 64);
                rect(xpos * width / mapsize, ypos * width / mapsize, width / mapsize, width / mapsize);

                if (keyPressed && (released == 1)) {
                    released = 0;
                    if (key == 'd' && (xpos < mapsize - 1) && grid2.grid[xpos + 1][ypos] != 'w')
                        xpos += 1;
                    if (key == 'a' && (xpos > 0) && grid2.grid[xpos - 1][ypos] != 'w')
                        xpos -= 1;
                    if (key == 's' && (ypos < mapsize - 1) && grid2.grid[xpos][ypos + 1] != 'w')
                        ypos += 1;
                    if (key == 'w' && (ypos > 0) && grid2.grid[xpos][ypos - 1] != 'w')
                        ypos -= 1;
                }
                textSize(20);
                fill(255);
                text("LVL", 40, (float) (0.65 * (width / mapsize)));
                text("TIME", 200, (float) (0.65 * (width / mapsize)));
                text("PRESS P TO VIEW CONTROLS", 400, (float) (0.65 * (width / mapsize)));

                PImage photo;
                photo = loadImage("Phase1UML-1.png");
                image(photo, 0, 0);
                }
                if(key == 'p') {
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
                if(key == 'r')
                    gamePaused=0;
                if(key == '2')
                    exit();
            }
    }

    @Override
    public void keyReleased() {
        super.keyReleased();
        if (released == 0) {
            released = 1;
        } else {
            released = 0;
        }
    }


    public static void main(String[] args) {
        PApplet.main("P_Game");
    }
}
