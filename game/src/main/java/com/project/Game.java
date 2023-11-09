package com.project;

import com.project.board.Board;
import com.project.enemy.Enemy;
import com.project.MainCharacter.MainCharacter;
import java.util.ArrayList;
import java.util.List;


public class Game {
    public Board board;
    /**
     * The current state of the game.
     */
    public State GameState;
    /**
     * The main player character in the game.
     */
    public MainCharacter character;
    /**
     * Enemies in the game.
     */
    public List<Enemy> enemies;

    public Game(){
        board = new Board();

        GameState = new State();
        character = new MainCharacter();
        enemies = new ArrayList<>();
    }

    /**
     * Starts the game, initializing game elements, character, and beginning gameplay.
     */
    public void startGame(){
        




    }

    /**
     * Ends the current game, closing the session.
     */
    public void endGame(){

    }

    /**
     * Updates the game state, typically called in each game tick.
     */
    public void updateGame(){

    }
    
}
