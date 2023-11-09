package com.project.board;

import com.project.boardElements.BoardElement;

public class Entrance implements BoardElement  {
    public Cell location;

    public Entrance(Cell l){
        location = l;
    }

    /**
     * print function to show in terminal
     */
    public String printme(){
        return "e";
    }
}
