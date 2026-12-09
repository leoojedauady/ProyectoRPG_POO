/**
 *
 * @author LeoMija
 */
package com.mycompany.proyectorpg_poo;

import com.mycompany.proyectorpg_poo.patterns.strategy.AttackStrategy;
import com.mycompany.proyectorpg_poo.patterns.strategy.PhysicalAttackStrategy;
import java.util.ArrayList;
import java.util.List;

public class Warrior extends Character {
    private static final long serialVersionUID = 1L;

    public Warrior(String name) {
        this(name, 1, 150);
    }

    public Warrior(String name, int level, int maxHealth) {
        super(name, level, maxHealth, 20, 12);
        this.attackStrategy = new PhysicalAttackStrategy();
    }

    @Override
    public List<AttackStrategy> getAvailableStrategies() {
        List<AttackStrategy> strategies = new ArrayList<>();
        strategies.add(new PhysicalAttackStrategy());
        return strategies;
    }

    @Override
    public String getCharacterType() {
        return "Warrior";
    }
}
