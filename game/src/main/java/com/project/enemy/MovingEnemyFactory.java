package com.project.enemy;

/**
 * The MovingEnemyFactory class is responsible for creating instances of the MovingEnemy class,
 * which are enemies that can move within the game environment. It provides a method to create
 * moving enemy objects.
 */
public class MovingEnemyFactory {
    /**
     * Creates a new MovingEnemy instance.
     *
     * @return A new MovingEnemy object.
     */
    public MovingEnemy createMovingEnemy() {
        return new MovingEnemy();
    }
}
