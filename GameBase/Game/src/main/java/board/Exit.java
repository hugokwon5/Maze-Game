package board;

import boardElements.BoardElement;

public class Exit implements BoardElement  {
    public Cell location;

    public Exit(Cell l){
        location = l;
    }
}
