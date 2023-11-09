package com.project.board;

import com.project.boardElements.BoardElement;

/**
 * The Wall class represents the boundaries or physical obstacles on the game board
 * that restrict movement or access to certain areas.
 */
public class Wall implements BoardElement{
    
    /**
     * Where the wall is
     */
    public Cell location;
    /**
     * Constructs a new Wall object.
     */
    public Wall(Cell c) {
        location = c;
        System.out.println("made new wall at position" + location.print());
    }

    /**
     * print function to show in terminal
     */
    public String printme(){
        return "W";
    }
}
