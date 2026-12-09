package com.mycompany.proyectorpg_poo.model.world;

import com.mycompany.proyectorpg_poo.model.enemies.Enemy;
import java.util.ArrayList;
import java.util.List;

/**
 * Los enemigos que aparecen al explorar un lugar.
 *
 * @author LeoMija
 */
public class Encounter {

    private List<Enemy> enemies = new ArrayList<>();

    public void addEnemy(Enemy enemy) {
        enemies.add(enemy);
    }

    public List<Enemy> getEnemies() {
        return enemies;
    }
}
