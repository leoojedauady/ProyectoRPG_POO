package com.mycompany.proyectorpg_poo.patterns.strategy;

import com.mycompany.proyectorpg_poo.Character;
import com.mycompany.proyectorpg_poo.Healable;
import com.mycompany.proyectorpg_poo.InvalidCharacterStateException;
import com.mycompany.proyectorpg_poo.interfaces.Combatant;
import com.mycompany.proyectorpg_poo.interfaces.DamageType;

/**
 * Ataque sagrado: daño mágico, solo para personajes que pueden curar.
 *
 * @author LeoMija
 */
public class HolyAttackStrategy implements AttackStrategy {
    private static final long serialVersionUID = 1L;

    private static final int HOLY_DAMAGE = 8;

    @Override
    public void execute(Character attacker, Combatant target) throws InvalidCharacterStateException {
        if (!(attacker instanceof Healable)) {
            throw new InvalidCharacterStateException(attacker.getName() + " no puede usar poder sagrado.");
        }

        int damage = attacker.getStrength() + HOLY_DAMAGE;

        System.out.println(attacker.getName() + " realiza un ataque sagrado a " + target.getName() + ".");
        target.receiveDamage(damage, DamageType.MAGIC);
    }

    @Override
    public String getName() {
        return "Sagrada";
    }

    @Override
    public String toString() {
        return getName();
    }
}
