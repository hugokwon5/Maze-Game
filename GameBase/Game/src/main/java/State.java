import reward.Punishment;
import reward.Reward;

public class State{
    public int points;
    public Reward rewards;
    public Punishment punshiments;
    public long timer;

    public State(){
        points = 0;
        timer = 0;
    }

    public void setReward(Reward r){

    }

    public void setPunishment(Punishment p){

    }

    public void removePunishment(){

    }


}