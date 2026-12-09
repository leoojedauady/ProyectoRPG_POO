/**
 *
 * @author LeoMija
 */
package com.mycompany.proyectorpg_poo;

/*
- Utiliza arco y flechas.
- Puede realizar ataques a distancia.
- Puede disponer de una cantidad limitada de flechas.
*/
public class Archer extends Character implements RangedAttacker {
    private static final long serialVersionUID = 1L;

    private int arrows;
    private int range;

    public Archer(String name) {
        this(name, 1, 110);
    }

    public Archer(String name, int level, int maxHealth) {
        super(name, level, maxHealth, 17, 7);
        this.arrows = 10;
        this.range = 30;
    }

    @Override
    public void attack(Character target) throws InvalidCharacterStateException {
        rangedAttack(target);
    }

    @Override
    public void rangedAttack(Character target) throws InvalidCharacterStateException {
        if (!isAlive()) {
            throw new InvalidCharacterStateException("El arquero " + name + " no puede atacar porque está muerto.");
        }
        if (target != null && !target.isAlive()) {
            throw new InvalidCharacterStateException("No se puede atacar a " + target.getName() + " porque ya está muerto.");
        }

        if (!hasAmmunition()) {
            System.out.println(name + " no tiene flechas.");
            return;
        }

        arrows--;

        System.out.println(name + " dispara una flecha desde " +
                range + " metros.");

        if (target != null) {
            target.receiveDamage(strength + 10);
        }
    }

    @Override
    public boolean hasAmmunition() {
        return arrows > 0;
    }

    public void reload() {
        arrows = 10;
        System.out.println(name + " recargó sus flechas.");
    }

    @Override
    public void defend(int damage) throws InvalidCharacterStateException {
        receiveDamage(damage);
    }

    public int getArrows() {
        return arrows;
    }

    @Override
    public String getCharacterType() {
        return "Archer";
    }

    @Override
    public String getSpecificInfo() {
        return "Flechas: " + arrows + " | Alcance: " + range + " m";
    }
}