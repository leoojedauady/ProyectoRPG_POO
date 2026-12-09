/**
 *
 * @author LeoMija
 */
package com.mycompany.proyectorpg_poo;

import com.mycompany.proyectorpg_poo.patterns.strategy.AttackStrategy;
import com.mycompany.proyectorpg_poo.patterns.strategy.HealingStrategy;
import com.mycompany.proyectorpg_poo.patterns.strategy.HolyAttackStrategy;
import com.mycompany.proyectorpg_poo.patterns.strategy.PhysicalAttackStrategy;
import java.util.ArrayList;
import java.util.List;

public class Priest extends Character implements Healable {
    private static final long serialVersionUID = 1L;

    public Priest(String name) {
        this(name, 1, 100);
    }

    public Priest(String name, int level, int maxHealth) {
        super(name, level, maxHealth, 8, 8);
        this.attackStrategy = new HolyAttackStrategy();
    }

    @Override
    public List<AttackStrategy> getAvailableStrategies() {
        List<AttackStrategy> strategies = new ArrayList<>();
        strategies.add(new HealingStrategy());
        strategies.add(new HolyAttackStrategy());
        strategies.add(new PhysicalAttackStrategy());
        return strategies;
    }

    @Override
    public String getCharacterType() {
        return "Priest";
    }

    @Override
    public void heal(Character target) throws InvalidCharacterStateException {
        if (!isAlive()) {
            throw new InvalidCharacterStateException("El sacerdote " + name + " no puede curar porque está muerto.");
        }
        if (target == null) {
            throw new InvalidCharacterStateException("No se ha especificado un objetivo válido para curar.");
        }
        if (!target.isAlive()) {
            throw new InvalidCharacterStateException("No se puede curar a " + target.getName() + " porque está muerto.");
        }

        int healing = 30;
        System.out.println(name + " cura a " + target.getName());
        target.healHealth(healing);
    }
}
