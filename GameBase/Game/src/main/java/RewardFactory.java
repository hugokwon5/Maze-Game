public class RewardFactory extends EnemyFactory{
    public Reward createReward(Cell location){
        return new Reward(location);
    }
}
