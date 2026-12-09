package com.mycompany.proyectorpg_poo.model.world;

import com.mycompany.proyectorpg_poo.Armor;
import com.mycompany.proyectorpg_poo.Difficulty;
import com.mycompany.proyectorpg_poo.Item;
import com.mycompany.proyectorpg_poo.Potion;
import com.mycompany.proyectorpg_poo.Weapon;
import com.mycompany.proyectorpg_poo.patterns.factory.EnemyFactory;
import java.util.ArrayList;
import java.util.List;

/**
 * Un lugar que se puede explorar.
 *
 * @author LeoMija
 */
public class Location {

    private String name;
    private String description;
    private Difficulty difficulty;
    private int enemyLevel;
    private String itemName;
    private String relatedQuest;
    private List<EnemyFactory> enemyFactories = new ArrayList<>();

    public Location(String name, String description, Difficulty difficulty, int enemyLevel,
                    String itemName, String relatedQuest) {
        this.name = name;
        this.description = description;
        this.difficulty = difficulty;
        this.enemyLevel = enemyLevel;
        this.itemName = itemName;
        this.relatedQuest = relatedQuest;
    }

    public void addEnemyFactory(EnemyFactory factory) {
        enemyFactories.add(factory);
    }

    // sale un enemigo por cada fábrica del lugar
    public Encounter createEncounter() {
        Encounter encounter = new Encounter();
        for (EnemyFactory factory : enemyFactories) {
            encounter.addEnemy(factory.createEnemy(enemyLevel));
        }
        return encounter;
    }

    // el objeto que se encuentra al ganar en este lugar
    public Item findItem(int id) {
        switch (itemName) {
            case "Espada":
                return new Weapon(id, "Espada", 3.0, 50, 15, "Espada");
            case "Armadura":
                return new Armor(id, "Armadura", 5.0, 80, 10, "Ligera");
            default:
                return new Potion(id, "Poción de vida", 20, "health", 30);
        }
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public String getRelatedQuest() {
        return relatedQuest;
    }
}
