package com.mycompany.proyectorpg_poo.systems;

import com.mycompany.proyectorpg_poo.Character;
import com.mycompany.proyectorpg_poo.model.enemies.Enemy;
import java.util.List;

/**
 * Reparte las recompensas de los combates.
 *
 * @author LeoMija
 */
public class LootManager {

    // da el oro de los enemigos derrotados
    public int giveEnemyGold(Character player, List<Enemy> enemies) {
        int gold = 0;
        for (Enemy enemy : enemies) {
            if (!enemy.isAlive()) {
                gold += enemy.getGoldReward();
            }
        }

        player.receiveGold(gold);
        System.out.println(player.getName() + " recibió " + gold + " de oro.");
        return gold;
    }
}
