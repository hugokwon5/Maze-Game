package MainCharacter;
import board.Cell;
import boardElements.BoardElement;

public class MainCharacter implements BoardElement{
    public Cell location;

    public MainCharacter(){

    }

    public void move(Direction direction){
        switch(direction){
            case EAST:
                
            case WEST:
            case NORTH:
            case SOUTH:
        }
    }

    public void interactWithCell(){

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