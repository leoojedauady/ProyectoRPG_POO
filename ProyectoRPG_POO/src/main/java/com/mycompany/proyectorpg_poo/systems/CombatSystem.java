package com.mycompany.proyectorpg_poo.systems;

import com.mycompany.proyectorpg_poo.Character;
import com.mycompany.proyectorpg_poo.Consumable;
import com.mycompany.proyectorpg_poo.InvalidCharacterStateException;
import com.mycompany.proyectorpg_poo.Item;
import com.mycompany.proyectorpg_poo.ItemNotFoundException;
import com.mycompany.proyectorpg_poo.MagicCaster;
import com.mycompany.proyectorpg_poo.Potion;
import com.mycompany.proyectorpg_poo.RangedAttacker;
import com.mycompany.proyectorpg_poo.model.enemies.Enemy;
import com.mycompany.proyectorpg_poo.patterns.observer.GameEvent;
import com.mycompany.proyectorpg_poo.patterns.observer.GameEventManager;
import java.util.ArrayList;
import java.util.List;

/**
 * Combate por turnos: el jugador contra uno o más enemigos.
 * El jugador ataca, se defiende o usa un objeto y luego atacan los enemigos vivos.
 *
 * @author LeoMija
 */
public class CombatSystem {

    private Character player;
    private List<Enemy> enemies;
    private ExperienceSystem experienceSystem;
    private LootManager lootManager;
    private GameEventManager eventManager;
    private boolean finished;
    private boolean playerWon;

    public CombatSystem(Character player, List<Enemy> enemies, ExperienceSystem experienceSystem,
            LootManager lootManager, GameEventManager eventManager) throws InvalidCharacterStateException {
        if (player == null || !player.isAlive()) {
            throw new InvalidCharacterStateException("El personaje no puede empezar un combate.");
        }
        if (enemies == null || enemies.isEmpty()) {
            throw new InvalidCharacterStateException("El combate necesita al menos un enemigo.");
        }

        this.player = player;
        this.enemies = new ArrayList<>(enemies);
        this.experienceSystem = experienceSystem;
        this.lootManager = lootManager;
        this.eventManager = eventManager;
        this.finished = false;
        this.playerWon = false;
    }

    // si no puede atacar (por ejemplo sin maná) sale la excepción y no pierde el turno
    public void attack(Enemy target) throws InvalidCharacterStateException {
        checkNotFinished();
        if (target == null || !enemies.contains(target)) {
            throw new InvalidCharacterStateException("Selecciona un enemigo del combate.");
        }

        player.attack(target);
        if (!target.isAlive()) {
            eventManager.notify(new GameEvent(GameEvent.Type.ENEMY_DEFEATED, target.getEnemyType(),
                    target.getName() + " fue derrotado."));
        }
        endPlayerTurn();
    }

    public void defend() throws InvalidCharacterStateException {
        checkNotFinished();
        player.defend();
        endPlayerTurn();
    }

    // en combate solo se pueden usar pociones y consumibles, y se gastan
    public void useItem(Item item) throws InvalidCharacterStateException, ItemNotFoundException {
        checkNotFinished();
        if (!(item instanceof Potion) && !(item instanceof Consumable)) {
            throw new InvalidCharacterStateException("En combate solo se pueden usar pociones y consumibles.");
        }
        if (!player.getInventory().getItems().contains(item)) {
            throw new ItemNotFoundException("El objeto no está en el inventario de " + player.getName() + ".");
        }

        item.use(player);
        player.getInventory().removeItem(item);
        endPlayerTurn();
    }

    private void endPlayerTurn() throws InvalidCharacterStateException {
        if (!allEnemiesDefeated()) {
            enemiesTurn();
        }
        player.stopDefending();

        if (allEnemiesDefeated()) {
            win();
        } else if (!player.isAlive()) {
            lose();
        }
    }

    private void enemiesTurn() throws InvalidCharacterStateException {
        for (Enemy enemy : enemies) {
            if (enemy.isAlive() && player.isAlive()) {
                enemy.attack(player);
            }
        }
    }

    private void win() {
        finished = true;
        playerWon = true;

        int experience = 0;
        for (Enemy enemy : enemies) {
            experience += enemy.getExperienceReward();
        }

        System.out.println(player.getName() + " ganó el combate.");
        experienceSystem.addExperience(player, experience);
        lootManager.giveEnemyGold(player, enemies);
        restoreResources();
    }

    // al perder: vuelve con la mitad de vida y pierde la mitad de su oro
    private void lose() {
        finished = true;
        playerWon = false;

        eventManager.notify(new GameEvent(GameEvent.Type.PLAYER_DEFEATED, player.getName(),
                player.getName() + " fue derrotado."));
        player.revive();

        int lostGold = player.getInventory().getGold() / 2;
        player.getInventory().removeGold(lostGold);
        System.out.println(player.getName() + " perdió " + lostGold + " de oro.");
        restoreResources();
    }

    // al terminar el combate se recupera el maná y las flechas
    private void restoreResources() {
        if (player instanceof MagicCaster) {
            ((MagicCaster) player).restoreMana();
        }
        if (player instanceof RangedAttacker) {
            ((RangedAttacker) player).reload();
        }
    }

    private boolean allEnemiesDefeated() {
        for (Enemy enemy : enemies) {
            if (enemy.isAlive()) {
                return false;
            }
        }
        return true;
    }

    private void checkNotFinished() throws InvalidCharacterStateException {
        if (finished) {
            throw new InvalidCharacterStateException("El combate ya terminó.");
        }
    }

    public Character getPlayer() {
        return player;
    }

    public List<Enemy> getEnemies() {
        return new ArrayList<>(enemies);
    }

    public List<Enemy> getAliveEnemies() {
        List<Enemy> alive = new ArrayList<>();
        for (Enemy enemy : enemies) {
            if (enemy.isAlive()) {
                alive.add(enemy);
            }
        }
        return alive;
    }

    public boolean isFinished() {
        return finished;
    }

    public boolean isPlayerWinner() {
        return playerWon;
    }
}
