public class GeneralRewardFactory extends RewardFactory{
    public Reward createReward(Cell location){
        return new Reward(location);
    }
    
}
