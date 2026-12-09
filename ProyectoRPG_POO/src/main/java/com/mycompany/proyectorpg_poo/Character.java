/*
 * Se define a los personajes
 * @author LeoMija
 */
package com.mycompany.proyectorpg_poo;

import com.mycompany.proyectorpg_poo.interfaces.Combatant;
import com.mycompany.proyectorpg_poo.interfaces.DamageType;
import com.mycompany.proyectorpg_poo.patterns.strategy.AttackStrategy;
import java.io.Serializable;
import java.util.List;

public abstract class Character implements Lootable, Combatant, Serializable {
    private static final long serialVersionUID = 1L;

    protected String name;
    protected int level;
    protected int health;
    protected int maxHealth;
    protected int strength;
    protected int defense;
    protected int experience;
    protected Inventory inventory;

    // STRATEGY: la forma de atacar se puede cambiar durante el juego
    protected AttackStrategy attackStrategy;
    protected boolean defending;

    public Character(String name, int level, int maxHealth,
                     int strength, int defense) {
        this.name = name;
        this.level = level;
        this.health = maxHealth;
        this.maxHealth = maxHealth;
        this.strength = strength;
        this.defense = defense;
        this.experience = 0;

        // COMPOSICIÓN: el inventario pertenece al personaje
        this.inventory = new Inventory(20, 100.0);
    }

    /**
     * Ataca a un objetivo usando la estrategia actual del personaje.
     *
     * @param target Objetivo del ataque (personaje o enemigo).
     * @throws InvalidCharacterStateException Si el atacante o el objetivo está muerto,
     *         o si no puede usar su estrategia (por ejemplo, sin maná).
     */
    public void attack(Combatant target) throws InvalidCharacterStateException {
        if (!isAlive()) {
            throw new InvalidCharacterStateException(name + " no puede atacar porque está muerto.");
        }
        if (target == null || !target.isAlive()) {
            throw new InvalidCharacterStateException("No se puede atacar a un objetivo derrotado.");
        }

        attackStrategy.execute(this, target);
    }

    // las estrategias que puede elegir cada tipo de personaje
    public abstract List<AttackStrategy> getAvailableStrategies();

    public abstract String getCharacterType();

    // daño extra del arma, por defecto no tiene
    public int getWeaponDamage() {
        return 0;
    }

    // durante este turno recibe la mitad del daño
    public void defend() {
        defending = true;
        System.out.println(name + " se defiende.");
    }

    public void stopDefending() {
        defending = false;
    }

    public boolean isDefending() {
        return defending;
    }

    // después de perder un combate vuelve con la mitad de su vida
    public void revive() {
        health = maxHealth / 2;
        System.out.println(name + " se recupera con " + health + " de vida.");
    }

    // cada clase lo sobreescribe con lo suyo (mana, flechas, etc)
    public String getSpecificInfo() {
        return "Sin información adicional";
    }

    public void levelUp() {
        level++;
        maxHealth += 20;
        health = maxHealth;
        strength += 5;
        defense += 3;

        System.out.println(name + " subió al nivel " + level);
    }

    public boolean isAlive() {
        return health > 0;
    }

    /**
     * Recibe una cantidad de daño.
     * 
     * @param damage Cantidad de daño a infligir.
     * @throws InvalidCharacterStateException Si el personaje ya está muerto.
     */
    public void receiveDamage(int damage) throws InvalidCharacterStateException {
        if (!isAlive()) {
            throw new InvalidCharacterStateException("El personaje '" + name + "' ya está muerto y no puede recibir más daño.");
        }

        int finalDamage = Math.max(0, damage - defense);
        if (defending) {
            finalDamage = finalDamage / 2;
        }
        health -= finalDamage;
        health = Math.max(health, 0);

        System.out.println(name + " recibió " + finalDamage +
                " de daño. Vida: " + health + "/" + maxHealth);
    }

    // los personajes reciben el daño igual sin importar si es físico o mágico
    @Override
    public void receiveDamage(int damage, DamageType type) throws InvalidCharacterStateException {
        receiveDamage(damage);
    }

    /**
     * Cura vida al personaje.
     * 
     * @param amount Cantidad de salud a recuperar.
     * @throws InvalidCharacterStateException Si el personaje está muerto o la cantidad es inválida.
     */
    public void healHealth(int amount) throws InvalidCharacterStateException {
        if (!isAlive()) {
            throw new InvalidCharacterStateException("No se puede curar a '" + name + "' porque está muerto.");
        }
        if (amount <= 0) {
            throw new InvalidCharacterStateException("La cantidad de curación debe ser mayor a 0.");
        }

        health += amount;
        health = Math.min(health, maxHealth);

        System.out.println(name + " recuperó " + amount +
                " de vida. Vida: " + health + "/" + maxHealth);
    }

    public void showStats() {
        System.out.println("\n--- " + name + " ---");
        System.out.println("Nivel: " + level);
        System.out.println("Vida: " + health + "/" + maxHealth);
        System.out.println("Fuerza: " + strength);
        System.out.println("Defensa: " + defense);
        System.out.println("Experiencia: " + experience);
    }

    public Inventory getInventory() {
        return inventory;
    }

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    public int getHealth() {
        return health;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getStrength() {
        return strength;
    }

    public int getDefense() {
        return defense;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }

    public AttackStrategy getAttackStrategy() {
        return attackStrategy;
    }

    public void setAttackStrategy(AttackStrategy attackStrategy) {
        this.attackStrategy = attackStrategy;
    }

    @Override
    public void receiveItem(Item item) throws InventoryFullException {
        inventory.addItem(item);
    }

    @Override
    public void receiveGold(int amount) {
        inventory.addGold(amount);
    }

    @Override
    public String toString() {
        return name + " (" + getCharacterType() + ")";
    }
}