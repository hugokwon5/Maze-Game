package reward;

import enemy.EnemyFactory;

public class PunishmentFactory extends EnemyFactory {

    public Punishment createPunishment(){
        return new Punishment();
    }
}
