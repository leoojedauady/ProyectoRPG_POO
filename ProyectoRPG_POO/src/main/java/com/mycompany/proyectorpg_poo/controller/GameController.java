package com.mycompany.proyectorpg_poo.controller;

import com.mycompany.proyectorpg_poo.Character;
import com.mycompany.proyectorpg_poo.Difficulty;
import com.mycompany.proyectorpg_poo.GameState;
import com.mycompany.proyectorpg_poo.InvalidCharacterStateException;
import com.mycompany.proyectorpg_poo.Item;
import com.mycompany.proyectorpg_poo.Quest;
import com.mycompany.proyectorpg_poo.QuestObjective;
import com.mycompany.proyectorpg_poo.model.quests.ObjectiveType;
import com.mycompany.proyectorpg_poo.model.world.Encounter;
import com.mycompany.proyectorpg_poo.model.world.GameWorld;
import com.mycompany.proyectorpg_poo.model.world.Location;
import com.mycompany.proyectorpg_poo.patterns.observer.GameEvent;
import com.mycompany.proyectorpg_poo.patterns.observer.GameEventManager;
import com.mycompany.proyectorpg_poo.systems.CombatSystem;
import com.mycompany.proyectorpg_poo.systems.ExperienceSystem;
import com.mycompany.proyectorpg_poo.systems.LootManager;
import java.util.Random;

/**
 * Controla la partida: el jugador, el lugar actual y la exploración.
 *
 * @author LeoMija
 */
public class GameController {

    private GameState gameState;
    private GameWorld world = new GameWorld();
    private GameEventManager eventManager;
    private ExperienceSystem experienceSystem;
    private LootManager lootManager = new LootManager();
    private Random random = new Random();

    private Character player;
    private Location currentLocation;
    private CombatSystem combat;

    public GameController(GameState gameState, GameEventManager eventManager, ExperienceSystem experienceSystem) {
        this.gameState = gameState;
        this.eventManager = eventManager;
        this.experienceSystem = experienceSystem;
    }

    // las 3 misiones fijas del juego (solo si no hay misiones todavía)
    public void createDefaultQuests() {
        if (gameState.getQuests().size() > 0) {
            return;
        }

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

    public void travelTo(Location location) throws InvalidCharacterStateException {
        if (player == null) {
            throw new InvalidCharacterStateException("Primero elige un personaje.");
        }
        currentLocation = location;
        eventManager.notify(new GameEvent(GameEvent.Type.LOCATION_REACHED, location.getName(),
                player.getName() + " llegó a " + location.getName() + "."));
    }

    // explorar siempre es un combate
    public CombatSystem explore() throws InvalidCharacterStateException {
        if (player == null || currentLocation == null) {
            throw new InvalidCharacterStateException("Elige un personaje y un lugar primero.");
        }
        Encounter encounter = currentLocation.createEncounter(random);
        combat = new CombatSystem(player, encounter.getEnemies(), experienceSystem, lootManager, eventManager);
        return combat;
    }

    // si se ganó el combate se encuentra un objeto del lugar (null si se perdió o no cupo)
    public Item collectReward() {
        if (combat == null || !combat.isFinished() || !combat.isPlayerWinner()) {
            return null;
        }
        Item item = currentLocation.findItem(getNextItemId(), random);
        combat = null;
        if (lootManager.giveItem(player, item)) {
            return item;
        }
        return null;
    }

    private int getNextItemId() {
        int max = 0;
        for (Character character : gameState.getCharacters().getAll()) {
            for (Item item : character.getInventory().getItems()) {
                if (item.getId() > max) {
                    max = item.getId();
                }
            }
        }
        return max + 1;
    }

    public GameWorld getWorld() {
        return world;
    }

    public Character getPlayer() {
        return player;
    }

    public void setPlayer(Character player) {
        this.player = player;
    }

    public Location getCurrentLocation() {
        return currentLocation;
    }

    public CombatSystem getCombat() {
        return combat;
    }
}
