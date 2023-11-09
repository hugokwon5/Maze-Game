package com.project.Main;

import javax.swing.JPanel;

import java.awt.Color;
import java.awt.Dimension;

public class GamePanel extends JPanel implements Runnable{

    final int originalTileSize = 16;
    final int scale = 3;

    final int TileSize = originalTileSize * scale;
    final int screensize = 16;
    final int screenlength = TileSize * screensize;

    Thread gameThread;

    public GamePanel(){

        this.setPreferredSize(new Dimension(screenlength, screenlength));
        this.setBackground(Color.BLACK);
        this.setDoubleBuffered(true);

    }
    public void StartGameThread() {

        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {
        
    }
    
}
