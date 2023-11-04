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