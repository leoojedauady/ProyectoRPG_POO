package com.mycompany.proyectorpg_poo.controller;

import com.mycompany.proyectorpg_poo.Character;
import com.mycompany.proyectorpg_poo.Difficulty;
import com.mycompany.proyectorpg_poo.GameState;
import com.mycompany.proyectorpg_poo.InvalidCharacterStateException;
import com.mycompany.proyectorpg_poo.Item;
import com.mycompany.proyectorpg_poo.Quest;
import com.mycompany.proyectorpg_poo.QuestObjective;
import com.mycompany.proyectorpg_poo.model.quests.ObjectiveType;
import com.mycompany.proyectorpg_poo.model.world.GameWorld;
import com.mycompany.proyectorpg_poo.model.world.Location;
import com.mycompany.proyectorpg_poo.patterns.observer.GameEvent;
import com.mycompany.proyectorpg_poo.patterns.observer.GameEventManager;
import com.mycompany.proyectorpg_poo.systems.CombatSystem;
import com.mycompany.proyectorpg_poo.systems.ExperienceSystem;
import com.mycompany.proyectorpg_poo.systems.LootManager;
import java.util.List;

/**
 * Controla la partida: el jugador, el lugar actual y la exploración.
 *
 * @author LeoMija
 */
public class GameController {

    private GameState gameState;
    private GameEventManager eventManager;
    private ExperienceSystem experienceSystem;
    private InventoryController inventoryController;
    private GameWorld world = new GameWorld();
    private LootManager lootManager = new LootManager();
    private CombatSystem combat;

    public GameController(GameState gameState, GameEventManager eventManager,
            ExperienceSystem experienceSystem, InventoryController inventoryController) {
        this.gameState = gameState;
        this.eventManager = eventManager;
        this.experienceSystem = experienceSystem;
        this.inventoryController = inventoryController;
    }

    // las 3 misiones fijas, se crean al empezar una partida nueva
    public void createDefaultQuests() {
        Quest forest = new Quest(1, "Limpiar el bosque", "Derrota 3 goblins.", Difficulty.EASY, 50, 30);
        forest.addObjective(new QuestObjective("Derrotar goblins", ObjectiveType.DEFEAT_ENEMY, "Goblin", 3));

        Quest crypt = new Quest(2, "Explorar la cripta", "Llega a la cripta y derrota 2 esqueletos.",
                Difficulty.NORMAL, 100, 60);
        crypt.addObjective(new QuestObjective("Llegar a la cripta", ObjectiveType.REACH_LOCATION, "Cripta", 1));
        crypt.addObjective(new QuestObjective("Derrotar esqueletos", ObjectiveType.DEFEAT_ENEMY, "Skeleton", 2));

        Quest dragon = new Quest(3, "Matar al dragón", "Derrota al dragón de la montaña.", Difficulty.HARD, 300, 200);
        dragon.addObjective(new QuestObjective("Derrotar al dragón", ObjectiveType.DEFEAT_ENEMY, "Dragon", 1));

        gameState.getQuests().add(forest);
        gameState.getQuests().add(crypt);
        gameState.getQuests().add(dragon);
    }

    // el jugador y el lugar se guardan en el GameState para que se guarden con la partida
    public void travelTo(Location location) {
        gameState.setCurrentLocation(location.getName());
        eventManager.notify(new GameEvent(GameEvent.Type.LOCATION_REACHED, location.getName(),
                getPlayer().getName() + " llegó a " + location.getName() + "."));
    }

    // explorar siempre es un combate
    public CombatSystem explore() throws InvalidCharacterStateException {
        combat = new CombatSystem(getPlayer(), getCurrentLocation().createEncounter().getEnemies(),
                experienceSystem, lootManager, eventManager);
        return combat;
    }

    // si se ganó el combate se encuentra el objeto del lugar (null si se perdió o no cupo)
    public Item collectReward() {
        if (!combat.isPlayerWinner()) {
            return null;
        }
        Item item = getCurrentLocation().findItem(inventoryController.getNextItemId());
        if (lootManager.giveItem(getPlayer(), item)) {
            return item;
        }
        return null;
    }

    public GameWorld getWorld() {
        return world;
    }

    public List<Character> getCharacters() {
        return gameState.getCharacters().getAll();
    }

    public Character getPlayer() {
        return gameState.getPlayer();
    }

    public void setPlayer(Character player) {
        gameState.setPlayer(player);
    }

    public Location getCurrentLocation() {
        return world.getLocation(gameState.getCurrentLocation());
    }

    public CombatSystem getCombat() {
        return combat;
    }

    // al cargar o empezar otra partida el combate que había se pierde
    public void cancelCombat() {
        combat = null;
    }
}
