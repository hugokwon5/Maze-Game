package reward;


import board.Cell;
import boardElements.BoardElement;

public class Reward implements BoardElement{
    public int rewardAmount;
    public boolean collected;
    public Cell location;

    public Reward(Cell location){
        
    }

    public int getRewardAmount(){

        return 0;
    }

    public boolean isCollected(){
        return true;
    }

    public void Collect(){

    }
    
}
