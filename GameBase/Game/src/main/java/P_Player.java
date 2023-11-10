import processing.core.*;
import processing.pdf.*;

public class P_Player {
    int trailLength;
    int xpos[];
    int ypos[];
    public int keyRel = 0;
    P_Player(){
        xpos = new int[]{2,-1,-1,-1,-1,-1,-1,-1};
        ypos = new int[]{2,-1,-1,-1,-1,-1,-1,-1};
        int trailLength = 0;
    }

    void movePlayer(boolean keyPressed, char key, P_Grid grid2){
        if (keyPressed && (keyRel == 1)) {
            keyRel = 0;
            if (key == 'd' && grid2.grid[xpos[0] + 1][ypos[0]] != 'w') {
                storePrev();
                xpos[0] += 1;
            }
            if (key == 'a' && grid2.grid[xpos[0] - 1][ypos[0]] != 'w') {
                storePrev();
                xpos[0] -= 1;
            }
            if (key == 's' && grid2.grid[xpos[0]][ypos[0] + 1] != 'w') {
                storePrev();
                ypos[0] += 1;
            }
            if (key == 'w' && grid2.grid[xpos[0]][ypos[0] - 1] != 'w') {
                storePrev();
                ypos[0] -= 1;
            }
        }
    }

    void storePrev(){
        int tempx[] = new int[8];
        int tempy[] = new int[8];
        System.arraycopy( xpos, 0, tempx, 0, xpos.length );
        System.arraycopy( ypos, 0, tempy, 0, ypos.length );
            for (int i = 0; i <7; i++) {
                xpos[i+1] = tempx[i];
                ypos[i+1] = tempy[i];
            }
        }











}
