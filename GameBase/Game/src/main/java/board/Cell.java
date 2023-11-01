package board;// import java.util.List;

import reward.Punishment;
import reward.Reward;

public class Cell {
    public Reward reward;
    public Punishment punishment;
    //public List<BoardElements> elements;
    public CellTypeEnum type;

    public boolean isEmpty(){
        return true;
    }

    public void interact(){
        
    }
}
