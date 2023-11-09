package board;

import boardElements.BoardElement;

public class Exit implements BoardElement  {
    public Cell location;

    public Exit(Cell l){
        location = l;
    }

    /**
     * print function to show in terminal
     */
    public String printme(){
        return "E";
    }
}
