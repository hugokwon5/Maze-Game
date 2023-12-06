import org.junit.jupiter.api.Test;
import reward.BonusReward;
import reward.GeneralReward;
import reward.Position;
import reward.Punishment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RewardTest {

    @Test
    public void GetterY() {
        BonusReward reward = new BonusReward(50, new Position(5, 3));
        assertEquals(3, reward.getY());
    }

    @Test
    public void GetterX() {
        GeneralReward reward = new GeneralReward(5, new Position(4, 3));
        assertEquals(4, reward.getX());
    }

    @Test
    public void GetterScore() {
        Punishment reward = new Punishment(500, new Position(6, 7));
        assertEquals(500, reward.getScoreValue());
    }

    @Test
    public void GetterCollected() {
        BonusReward reward = new BonusReward(50, new Position(5, 3));
        assertEquals(false, reward.isCollected());
    }

    @Test
    public void Collected() {
        BonusReward reward = new BonusReward(50, new Position(5, 3));
        reward.collect();
        assertTrue(reward.isCollected());
    }

}
