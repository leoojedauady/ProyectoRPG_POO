package com.mycompany.proyectorpg_poo.systems;

import com.mycompany.proyectorpg_poo.Character;
import com.mycompany.proyectorpg_poo.InventoryFullException;
import com.mycompany.proyectorpg_poo.Item;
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

    // si el inventario está lleno el objeto se pierde
    public boolean giveItem(Character player, Item item) {
        try {
            player.receiveItem(item);
            System.out.println(player.getName() + " encontró: " + item.getName());
            return true;
        } catch (InventoryFullException e) {
            System.out.println("Inventario lleno, se perdió: " + item.getName());
            return false;
        }
    }
}
