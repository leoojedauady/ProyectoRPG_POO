package com.mycompany.proyectorpg_poo.patterns.factory;

import com.mycompany.proyectorpg_poo.model.enemies.Dragon;
import com.mycompany.proyectorpg_poo.model.enemies.Enemy;

/**
 * Fábrica que crea enemigos de tipo Dragon.
 *
 * @author LeoMija
 */
public class DragonFactory extends EnemyFactory {

    @Override
    public Enemy createEnemy(int level) {
        return new Dragon(level);
    }
}
