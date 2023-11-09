package com.project.enemy;

/**
 * The EnemyFactory class is responsible for creating instances of the Enemy class.
 * It provides a method to create enemy objects.
 */
public class EnemyFactory {
    /**
     * Creates a new Enemy instance.
     *
     * @return A new Enemy object.
     */
    public Enemy createEnemy() {
        return new Enemy();
    }
}
