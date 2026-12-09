/**
 *
 * @author LeoMija
 */
package com.mycompany.proyectorpg_poo;

import com.mycompany.proyectorpg_poo.patterns.strategy.AttackStrategy;
import com.mycompany.proyectorpg_poo.patterns.strategy.PhysicalAttackStrategy;
import com.mycompany.proyectorpg_poo.patterns.strategy.RangedAttackStrategy;
import java.util.ArrayList;
import java.util.List;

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
        this.attackStrategy = new RangedAttackStrategy();
    }

    @Override
    public List<AttackStrategy> getAvailableStrategies() {
        List<AttackStrategy> strategies = new ArrayList<>();
        strategies.add(new RangedAttackStrategy());
        strategies.add(new PhysicalAttackStrategy());
        return strategies;
    }

    @Override
    public boolean hasAmmunition() {
        return arrows > 0;
    }

    @Override
    public void useArrow() {
        if (arrows > 0) {
            arrows--;
        }
    }

    @Override
    public void reload() {
        arrows = 10;
        System.out.println(name + " recargó sus flechas.");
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
