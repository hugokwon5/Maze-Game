package com.project.reward;

import com.project.enemy.EnemyFactory;

public class PunishmentFactory extends EnemyFactory {
    /**
     * Creates a punishment.
     *
     * @return A new Punishment object.
     */
    public Punishment createPunishment(){
        return new Punishment();
    }
}
