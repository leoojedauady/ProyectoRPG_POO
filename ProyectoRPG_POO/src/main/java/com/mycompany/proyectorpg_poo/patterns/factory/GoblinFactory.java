package com.mycompany.proyectorpg_poo.patterns.factory;

import com.mycompany.proyectorpg_poo.model.enemies.Goblin;
import com.mycompany.proyectorpg_poo.model.enemies.Enemy;

/**
 * Fábrica que crea enemigos de tipo Goblin.
 *
 * @author LeoMija
 */
public class GoblinFactory extends EnemyFactory {

    @Override
    public Enemy createEnemy(int level) {
        return new Goblin(level);
    }
}
