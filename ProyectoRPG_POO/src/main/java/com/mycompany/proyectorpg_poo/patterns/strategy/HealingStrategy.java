package com.mycompany.proyectorpg_poo.patterns.strategy;

import com.mycompany.proyectorpg_poo.Character;
import com.mycompany.proyectorpg_poo.Healable;
import com.mycompany.proyectorpg_poo.InvalidCharacterStateException;
import com.mycompany.proyectorpg_poo.interfaces.Combatant;

/**
 * Curación: el personaje se cura a sí mismo en lugar de atacar.
 *
 * @author LeoMija
 */
public class HealingStrategy implements AttackStrategy {
    private static final long serialVersionUID = 1L;

    // el objetivo no se usa porque el personaje se cura a sí mismo
    @Override
    public void execute(Character attacker, Combatant target) throws InvalidCharacterStateException {
        if (!(attacker instanceof Healable)) {
            throw new InvalidCharacterStateException(attacker.getName() + " no sabe curar.");
        }

        ((Healable) attacker).heal(attacker);
    }

    @Override
    public String getName() {
        return "Curación";
    }

    @Override
    public String toString() {
        return getName();
    }
}
