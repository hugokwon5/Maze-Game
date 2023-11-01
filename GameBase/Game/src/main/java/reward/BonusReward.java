package reward;

import board.Cell;

public class BonusReward extends Reward {
    public long expitationTime; 
    
    public BonusReward(Cell location){
        super(location);
    }
    public void collect(){

    }

    public boolean isExpired(){

        return true;
    }
    
}
