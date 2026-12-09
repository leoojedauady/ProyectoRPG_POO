package com.mycompany.proyectorpg_poo.patterns.strategy;

import com.mycompany.proyectorpg_poo.Character;
import com.mycompany.proyectorpg_poo.InvalidCharacterStateException;
import com.mycompany.proyectorpg_poo.MagicCaster;
import com.mycompany.proyectorpg_poo.interfaces.Combatant;
import com.mycompany.proyectorpg_poo.interfaces.DamageType;

/**
 * Ataque mágico: gasta maná y hace daño mágico.
 *
 * @author LeoMija
 */
public class MagicAttackStrategy implements AttackStrategy {
    private static final long serialVersionUID = 1L;

    private static final int MANA_COST = 20;
    private static final int SPELL_DAMAGE = 30;

    @Override
    public void execute(Character attacker, Combatant target) throws InvalidCharacterStateException {
        if (!(attacker instanceof MagicCaster)) {
            throw new InvalidCharacterStateException(attacker.getName() + " no sabe usar magia.");
        }

        MagicCaster caster = (MagicCaster) attacker;
        if (!caster.hasMana()) {
            throw new InvalidCharacterStateException(attacker.getName() + " no tiene suficiente maná.");
        }

        caster.spendMana(MANA_COST);
        int damage = attacker.getStrength() + SPELL_DAMAGE;

        System.out.println(attacker.getName() + " lanza una bola de fuego a " + target.getName() + ".");
        target.receiveDamage(damage, DamageType.MAGIC);
    }

    @Override
    public String getName() {
        return "Mágica";
    }

    @Override
    public String toString() {
        return getName();
    }
}
