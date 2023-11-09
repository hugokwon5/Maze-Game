package com.project;


import java.util.Random;

public class P_Grid {
    Random rn = new Random();
    public char[][] grid;
    int mapsize = 20;

    P_Grid(){

        grid = makeGrid();

    }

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

}
