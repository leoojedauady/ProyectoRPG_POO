package com.mycompany.proyectorpg_poo.patterns.factory;

import com.mycompany.proyectorpg_poo.model.enemies.Enemy;

/**
 * Factory Method para crear enemigos.
 * Cada subclase decide qué tipo concreto de enemigo se crea.
 *
 * @author LeoMija
 */
public abstract class EnemyFactory {

    public abstract Enemy createEnemy(int level);
}
