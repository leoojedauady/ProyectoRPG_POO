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

    private Weapon weapon;

    public Warrior(String name) {
        this(name, 1, 150);
    }

    public Warrior(String name, int level, int maxHealth) {
        super(name, level, maxHealth, 20, 12);
        this.attackStrategy = new PhysicalAttackStrategy();
    }

    public void equipWeapon(Weapon weapon) {
        this.weapon = weapon;
        System.out.println(name + " equipó " + weapon.getName());
    }

    @Override
    public List<AttackStrategy> getAvailableStrategies() {
        List<AttackStrategy> strategies = new ArrayList<>();
        strategies.add(new PhysicalAttackStrategy());
        return strategies;
    }

    @Override
    public int getWeaponDamage() {
        if (weapon != null) {
            return weapon.calculateDamage();
        }
        return 0;
    }

    public Weapon getWeapon() {
        return weapon;
    }

    @Override
    public String getCharacterType() {
        return "Warrior";
    }

    @Override
    public String getSpecificInfo() {
        return "Arma equipada: " + (weapon != null ? weapon.getName() : "ninguna");
    }
}
