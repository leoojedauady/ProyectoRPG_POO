package com.mycompany.proyectorpg_poo.patterns.factory;

import com.mycompany.proyectorpg_poo.model.enemies.Skeleton;
import com.mycompany.proyectorpg_poo.model.enemies.Enemy;

/**
 * Fábrica que crea enemigos de tipo Skeleton.
 *
 * @author LeoMija
 */
public class SkeletonFactory extends EnemyFactory {

    @Override
    public Enemy createEnemy(int level) {
        return new Skeleton(level);
    }
}
