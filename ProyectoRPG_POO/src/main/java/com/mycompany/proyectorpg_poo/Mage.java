/**
 *
 * @author LeoMija
 */
package com.mycompany.proyectorpg_poo;

import com.mycompany.proyectorpg_poo.patterns.strategy.AttackStrategy;
import com.mycompany.proyectorpg_poo.patterns.strategy.MagicAttackStrategy;
import com.mycompany.proyectorpg_poo.patterns.strategy.PhysicalAttackStrategy;
import java.util.ArrayList;
import java.util.List;

public class Mage extends Character implements MagicCaster {
    private static final long serialVersionUID = 1L;

    private int mana;
    private int maxMana;

    public Mage(String name) {
        this(name, 1, 100);
    }

    public Mage(String name, int level, int maxHealth) {
        super(name, level, maxHealth, 10, 5);
        this.maxMana = 120;
        this.mana = maxMana;
        this.attackStrategy = new MagicAttackStrategy();
    }

    @Override
    public List<AttackStrategy> getAvailableStrategies() {
        List<AttackStrategy> strategies = new ArrayList<>();
        strategies.add(new MagicAttackStrategy());
        strategies.add(new PhysicalAttackStrategy());
        return strategies;
    }

    @Override
    public boolean hasMana() {
        return mana >= 20;
    }

    @Override
    public void spendMana(int amount) {
        mana -= amount;
        mana = Math.max(mana, 0);
    }

    @Override
    public void addMana(int amount) {
        mana += amount;
        mana = Math.min(mana, maxMana);
        System.out.println(name + " recuperó " + amount + " de maná. Maná: " + mana + "/" + maxMana);
    }

    @Override
    public void restoreMana() {
        mana = maxMana;
        System.out.println(name + " restauró su maná.");
    }

    public int getMana() {
        return mana;
    }

    public int getMaxMana() {
        return maxMana;
    }

    @Override
    public String getCharacterType() {
        return "Mage";
    }

    @Override
    public String getSpecificInfo() {
        return "Maná: " + mana + "/" + maxMana;
    }
}
