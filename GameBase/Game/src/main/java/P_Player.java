import reward.RewardClient;

public class P_Player {
    public int keyRel = 0;
    private int trailLength;
    private int xpos[];
    private int ypos[];
    private int score = 0;
    private int rewards = 0;


    P_Player() {
        xpos = new int[]{1, -1, -1, -1, -1, -1, -1, -1};
        ypos = new int[]{2, -1, -1, -1, -1, -1, -1, -1};
        int trailLength = 0;
    }

    void movePlayer(boolean keyPressed, char key, P_Grid grid2) {
        if (keyPressed && (keyRel == 1)) {
            keyRel = 0;

            if (key == 'd' && grid2.getGrid()[xpos[0] + 1][ypos[0]] != 'w') {
                storePrev();
                xpos[0] += 1;
            } else if (key == 'a' && grid2.getGrid()[xpos[0] - 1][ypos[0]] != 'w') {
                storePrev();
                xpos[0] -= 1;
            } else if (key == 's' && grid2.getGrid()[xpos[0]][ypos[0] + 1] != 'w') {
                storePrev();
                ypos[0] += 1;
            } else if (key == 'w' && grid2.getGrid()[xpos[0]][ypos[0] - 1] != 'w') {
                storePrev();
                ypos[0] -= 1;
            }

            char cellType = grid2.getGrid()[xpos[0]][ypos[0]];
            if (cellType == 'b' || cellType == 'r' || cellType == 'u') {
                if(cellType == 'r')
                    rewards++;
                RewardClient rewardClient = RewardClient.getInstance(grid2.getMapSize());
                score += rewardClient.collectReward(xpos[0], ypos[0]);
                // Reset the cell to a path cell.
                grid2.setGrid(xpos[0], ypos[0], 'p');
            }
        }
    }


    void storePrev() {
        int tempx[] = new int[8];
        int tempy[] = new int[8];
        System.arraycopy(xpos, 0, tempx, 0, xpos.length);
        System.arraycopy(ypos, 0, tempy, 0, ypos.length);
        for (int i = 0; i < 7; i++) {
            xpos[i + 1] = tempx[i];
            ypos[i + 1] = tempy[i];
        }
    }

    int[] getXPos() {
        return xpos;
    }

    void setXPos(int value, int index) {
        xpos[index] = value;
    }

    int[] getYPos() {
        return ypos;
    }

    void setYPos(int value, int index) {
        ypos[index] = value;
    }

    int getScore() {
        return score;
    }

    void setScore(int value) {
        score = value;
    }

    void addScore(int value) {
        score += value;
    }

    int getRewards() {
        return rewards;
    }

    int getTrailLength() {
        return trailLength;
    }
}
