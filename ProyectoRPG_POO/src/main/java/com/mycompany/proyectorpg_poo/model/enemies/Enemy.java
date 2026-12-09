package com.mycompany.proyectorpg_poo.model.enemies;

import com.mycompany.proyectorpg_poo.InvalidCharacterStateException;
import com.mycompany.proyectorpg_poo.interfaces.Combatant;
import com.mycompany.proyectorpg_poo.interfaces.DamageType;
import java.io.Serializable;

/**
 * Clase base de los enemigos del juego.
 *
 * @author LeoMija
 */
public abstract class Enemy implements Combatant, Serializable {
    private static final long serialVersionUID = 1L;

    protected String name;
    protected int level;
    protected int health;
    protected int maxHealth;
    protected int attack;
    protected int defense;
    protected int experienceReward;
    protected int goldReward;
    protected int turnCount; // cuantas veces ha atacado, lo usan los ataques especiales

    public Enemy(String name, int level, int maxHealth, int attack, int defense,
                 int experienceReward, int goldReward) {
        this.name = name;
        this.level = level;
        this.maxHealth = maxHealth;
        this.health = maxHealth;
        this.attack = attack;
        this.defense = defense;
        this.experienceReward = experienceReward;
        this.goldReward = goldReward;
        this.turnCount = 0;
    }

    /**
     * Ataca a un objetivo. Cada enemigo tiene su propia forma de atacar.
     *
     * @param target Objetivo del ataque.
     * @throws InvalidCharacterStateException Si el enemigo o el objetivo ya están derrotados.
     */
    public abstract void attack(Combatant target) throws InvalidCharacterStateException;

    public abstract String getEnemyType();

    protected void checkCanAttack(Combatant target) throws InvalidCharacterStateException {
        if (!isAlive()) {
            throw new InvalidCharacterStateException("El enemigo " + name + " no puede atacar porque fue derrotado.");
        }
        if (target == null || !target.isAlive()) {
            throw new InvalidCharacterStateException("No se puede atacar a un objetivo derrotado.");
        }
    }

    @Override
    public void receiveDamage(int damage, DamageType type) throws InvalidCharacterStateException {
        if (!isAlive()) {
            throw new InvalidCharacterStateException("El enemigo " + name + " ya fue derrotado.");
        }

        int finalDamage = calculateDamage(damage, type);
        health -= finalDamage;
        health = Math.max(health, 0);

        System.out.println(name + " recibió " + finalDamage +
                " de daño. Vida: " + health + "/" + maxHealth);
    }

    // cada enemigo puede cambiar como le afecta el daño
    protected int calculateDamage(int damage, DamageType type) {
        return Math.max(0, damage - defense);
    }

    @Override
    public boolean isAlive() {
        return health > 0;
    }

    @Override
    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    @Override
    public int getHealth() {
        return health;
    }

    @Override
    public int getMaxHealth() {
        return maxHealth;
    }

    public int getAttack() {
        return attack;
    }

    public int getDefense() {
        return defense;
    }

    public int getExperienceReward() {
        return experienceReward;
    }

    public int getGoldReward() {
        return goldReward;
    }

    @Override
    public String toString() {
        return name + " (Nv. " + level + ")";
    }
}
