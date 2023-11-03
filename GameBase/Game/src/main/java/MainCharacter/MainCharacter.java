package MainCharacter;
import board.Cell;
import boardElements.BoardElement;

public class MainCharacter implements BoardElement{
    public Cell location;

    public MainCharacter(){

    }

    public void move(Direction direction){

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