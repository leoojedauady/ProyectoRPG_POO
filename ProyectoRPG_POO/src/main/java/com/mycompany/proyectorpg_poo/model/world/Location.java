package com.mycompany.proyectorpg_poo.model.world;

import com.mycompany.proyectorpg_poo.Armor;
import com.mycompany.proyectorpg_poo.Difficulty;
import com.mycompany.proyectorpg_poo.Item;
import com.mycompany.proyectorpg_poo.Potion;
import com.mycompany.proyectorpg_poo.Weapon;
import com.mycompany.proyectorpg_poo.patterns.factory.EnemyFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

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
    private int maxEnemies;
    private String relatedQuest;
    private List<EnemyFactory> enemyFactories = new ArrayList<>();
    private List<String> itemNames = new ArrayList<>();

    public Location(String name, String description, Difficulty difficulty, int enemyLevel,
                    int maxEnemies, String relatedQuest) {
        this.name = name;
        this.description = description;
        this.difficulty = difficulty;
        this.enemyLevel = enemyLevel;
        this.maxEnemies = maxEnemies;
        this.relatedQuest = relatedQuest;
    }

    public void addEnemyFactory(EnemyFactory factory) {
        enemyFactories.add(factory);
    }

    public void addItemName(String itemName) {
        itemNames.add(itemName);
    }

    // de 1 a maxEnemies enemigos al azar de los que hay en el lugar
    public Encounter createEncounter(Random random) {
        Encounter encounter = new Encounter();
        int amount = 1 + random.nextInt(maxEnemies);
        for (int i = 0; i < amount; i++) {
            EnemyFactory factory = enemyFactories.get(random.nextInt(enemyFactories.size()));
            encounter.addEnemy(factory.createEnemy(enemyLevel));
        }
        return encounter;
    }

    // un objeto al azar de los que se pueden encontrar aquí
    public Item findItem(int id, Random random) {
        String itemName = itemNames.get(random.nextInt(itemNames.size()));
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

    public List<String> getItemNames() {
        return itemNames;
    }

    @Override
    public String toString() {
        return name + " (" + difficulty + ")";
    }
}
