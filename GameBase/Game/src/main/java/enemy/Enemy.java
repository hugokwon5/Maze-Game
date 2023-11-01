package enemy;

import board.Cell;

public class Enemy {
    public Cell location;
    public int penaltyAmount;

    public Cell getLocation(){
        return location;
    }

    public int getPenaltyAmount(){
        return penaltyAmount;
    }
}
