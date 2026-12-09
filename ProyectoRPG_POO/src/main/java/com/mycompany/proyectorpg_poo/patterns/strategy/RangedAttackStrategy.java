package com.mycompany.proyectorpg_poo.patterns.strategy;

import com.mycompany.proyectorpg_poo.Character;
import com.mycompany.proyectorpg_poo.InvalidCharacterStateException;
import com.mycompany.proyectorpg_poo.RangedAttacker;
import com.mycompany.proyectorpg_poo.interfaces.Combatant;
import com.mycompany.proyectorpg_poo.interfaces.DamageType;

/**
 * Ataque a distancia: gasta una flecha.
 *
 * @author LeoMija
 */
public class RangedAttackStrategy implements AttackStrategy {
    private static final long serialVersionUID = 1L;

    private static final int ARROW_DAMAGE = 10;

    @Override
    public void execute(Character attacker, Combatant target) throws InvalidCharacterStateException {
        if (!(attacker instanceof RangedAttacker)) {
            throw new InvalidCharacterStateException(attacker.getName() + " no puede atacar a distancia.");
        }

        RangedAttacker archer = (RangedAttacker) attacker;
        if (!archer.hasAmmunition()) {
            throw new InvalidCharacterStateException(attacker.getName() + " no tiene flechas.");
        }

        archer.useArrow();
        int damage = attacker.getStrength() + ARROW_DAMAGE;

        System.out.println(attacker.getName() + " dispara una flecha a " + target.getName() + ".");
        target.receiveDamage(damage, DamageType.PHYSICAL);
    }

    @Override
    public String getName() {
        return "A distancia";
    }

    @Override
    public String toString() {
        return getName();
    }
}
