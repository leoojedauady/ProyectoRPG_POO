package com.mycompany.proyectorpg_poo.patterns.strategy;

import com.mycompany.proyectorpg_poo.Character;
import com.mycompany.proyectorpg_poo.InvalidCharacterStateException;
import com.mycompany.proyectorpg_poo.interfaces.Combatant;
import com.mycompany.proyectorpg_poo.interfaces.DamageType;

/**
 * Ataque cuerpo a cuerpo: fuerza + daño del arma. Lo pueden usar todos.
 *
 * @author LeoMija
 */
public class PhysicalAttackStrategy implements AttackStrategy {
    private static final long serialVersionUID = 1L;

    @Override
    public void execute(Character attacker, Combatant target) throws InvalidCharacterStateException {
        int damage = attacker.getStrength() + attacker.getWeaponDamage();

        System.out.println(attacker.getName() + " ataca a " + target.getName() + " cuerpo a cuerpo.");
        target.receiveDamage(damage, DamageType.PHYSICAL);
    }

    @Override
    public String getName() {
        return "Física";
    }

    @Override
    public String toString() {
        return getName();
    }
}
