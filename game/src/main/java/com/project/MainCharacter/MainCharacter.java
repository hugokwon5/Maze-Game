package com.project.MainCharacter;
import com.project.board.Cell;
import com.project.boardElements.BoardElement; 

public class MainCharacter implements BoardElement{
    public Cell location;
    public int score;

    public MainCharacter(){

    }

    public void move(Direction direction){

        switch(direction){
            case EAST:
                interactWithCell(location.east);
                break;
            case WEST:
                interactWithCell(location.west);
                break;
            case NORTH:
                interactWithCell(location.north);
                break;
            case SOUTH:
                interactWithCell(location.south);
                break;
        }
    }

    public void interactWithCell(Cell l){
        if(!l.IsThereAWall()){
            score += l.interact();
        }
    }
    
    public Cell getLocation(){
        return location;
    }
    
    /**
     * print function to show in terminal
     */
    public String printme(){
        return "M";
    }
}