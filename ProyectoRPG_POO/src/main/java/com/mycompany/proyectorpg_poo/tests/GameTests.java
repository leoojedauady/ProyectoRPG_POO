package com.mycompany.proyectorpg_poo.tests;

import com.mycompany.proyectorpg_poo.Character;
import com.mycompany.proyectorpg_poo.GamePersistence;
import com.mycompany.proyectorpg_poo.GameState;
import com.mycompany.proyectorpg_poo.InvalidCharacterStateException;
import com.mycompany.proyectorpg_poo.Mage;
import com.mycompany.proyectorpg_poo.Potion;
import com.mycompany.proyectorpg_poo.Quest;
import com.mycompany.proyectorpg_poo.Warrior;
import com.mycompany.proyectorpg_poo.controller.GameController;
import com.mycompany.proyectorpg_poo.controller.InventoryController;
import com.mycompany.proyectorpg_poo.model.enemies.Enemy;
import com.mycompany.proyectorpg_poo.patterns.factory.GoblinFactory;
import com.mycompany.proyectorpg_poo.patterns.factory.WarriorFactory;
import com.mycompany.proyectorpg_poo.patterns.observer.GameEventManager;
import com.mycompany.proyectorpg_poo.patterns.observer.QuestProgressObserver;
import com.mycompany.proyectorpg_poo.patterns.strategy.MagicAttackStrategy;
import com.mycompany.proyectorpg_poo.systems.CombatSystem;
import com.mycompany.proyectorpg_poo.systems.ExperienceSystem;
import com.mycompany.proyectorpg_poo.systems.LootManager;
import com.mycompany.proyectorpg_poo.systems.QuestManager;
import java.util.ArrayList;
import java.util.List;

/**
 * Pruebas sencillas del juego (sin JUnit): cada prueba imprime OK o FAIL.
 * Se corre como cualquier main.
 *
 * @author LeoMija
 */
public class GameTests {

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            System.out.println("[OK]   " + name);
            passed++;
        } else {
            System.out.println("[FAIL] " + name);
            failed++;
        }
    }

    public static void main(String[] args) {
        System.out.println("===== PRUEBAS DEL RPG =====");

        // 1. Factory Method
        Character warrior = new WarriorFactory().createCharacter("Leo", 150);
        check("WarriorFactory crea un Warrior de nivel 1", warrior instanceof Warrior && warrior.getLevel() == 1);

        Enemy goblin = new GoblinFactory().createEnemy(2);
        check("GoblinFactory nivel 2 tiene 50 de vida", goblin.getMaxHealth() == 50);

        // 2. Strategy
        try {
            Mage mage = new Mage("Merlin", 1, 100);
            mage.setAttackStrategy(new MagicAttackStrategy());
            mage.attack(new GoblinFactory().createEnemy(1));
            check("El ataque mágico gasta 20 de maná", mage.getMana() == 100);
        } catch (InvalidCharacterStateException e) {
            check("El ataque mágico gasta 20 de maná", false);
        }

        try {
            Mage mage = new Mage("Merlin", 1, 100);
            mage.setAttackStrategy(new MagicAttackStrategy());
            Enemy target = new GoblinFactory().createEnemy(10);
            for (int i = 0; i < 7; i++) {
                mage.attack(target);
            }
            check("Sin maná no se puede usar magia", false);
        } catch (InvalidCharacterStateException e) {
            check("Sin maná no se puede usar magia", true);
        }

        // 3. Experiencia
        GameEventManager eventManager = new GameEventManager();
        ExperienceSystem experienceSystem = new ExperienceSystem(eventManager);
        Character hero = new Warrior("Hero", 1, 150);
        experienceSystem.addExperience(hero, 100);
        check("Con 100 de experiencia sube a nivel 2", hero.getLevel() == 2);

        // 4. Combate (integración)
        try {
            Character player = new Warrior("Leo", 1, 150);
            List<Enemy> enemies = new ArrayList<>();
            enemies.add(new GoblinFactory().createEnemy(1));
            CombatSystem combat = new CombatSystem(player, enemies, experienceSystem, new LootManager(), eventManager);
            while (!combat.isFinished()) {
                combat.attack(combat.getAliveEnemies().get(0));
            }
            check("El guerrero le gana a un goblin y recibe oro", combat.isPlayerWinner()
                    && player.getInventory().getGold() > 0);
        } catch (InvalidCharacterStateException e) {
            check("El guerrero le gana a un goblin y recibe oro", false);
        }

        // 5. Observer + misiones (integración)
        GameState state = new GameState();
        GameEventManager events = new GameEventManager();
        ExperienceSystem experience = new ExperienceSystem(events);
        QuestManager questManager = new QuestManager(state.getQuests(), experience, events);
        events.subscribe(new QuestProgressObserver(questManager));
        GameController controller = new GameController(state, events, experience,
                new InventoryController(state.getCharacters()));
        controller.createDefaultQuests();

        Character player = new Warrior("Leo", 1, 300);
        state.getCharacters().add(player);
        controller.setPlayer(player);
        Quest forestQuest = state.getQuests().get(0);
        try {
            forestQuest.addParticipant(player);
            controller.travelTo(controller.getWorld().getLocations().get(0)); // Bosque
            for (int i = 0; i < 3; i++) {
                CombatSystem combat = controller.explore();
                while (!combat.isFinished()) {
                    combat.attack(combat.getAliveEnemies().get(0));
                }
                controller.collectReward();
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        check("Al derrotar 3 goblins se completa 'Limpiar el bosque'", forestQuest.isCompleted());
        check("Al ganar se encuentra el objeto del lugar", player.getInventory().getItemCount() == 3);

        // 6. Inventario lleno
        Character full = new Warrior("Lleno", 1, 100);
        LootManager lootManager = new LootManager();
        for (int i = 0; i < 20; i++) {
            lootManager.giveItem(full, new Potion(i, "Poción", 10, "health", 10));
        }
        check("Si el inventario está lleno el objeto se pierde",
                !lootManager.giveItem(full, new Potion(99, "Poción", 10, "health", 10)));

        // 7. Persistencia
        try {
            GamePersistence persistence = new GamePersistence();
            persistence.saveGame(state, "prueba_guardado.dat");
            GameState loaded = persistence.loadGame("prueba_guardado.dat");
            persistence.deleteSave("prueba_guardado.dat");
            check("Al cargar se recupera el jugador y el lugar", loaded.getPlayer().getName().equals("Leo")
                    && loaded.getCurrentLocation().equals("Bosque"));
            check("El jugador cargado es el mismo objeto que el de la lista",
                    loaded.getPlayer() == loaded.getCharacters().get(0));
        } catch (Exception e) {
            check("Guardar y cargar la partida", false);
        }

        System.out.println("===== " + passed + " OK, " + failed + " FAIL =====");
    }
}
