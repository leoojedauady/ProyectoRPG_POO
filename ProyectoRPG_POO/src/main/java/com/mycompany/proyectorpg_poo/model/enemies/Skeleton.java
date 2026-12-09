package com.mycompany.proyectorpg_poo.model.enemies;

import com.mycompany.proyectorpg_poo.InvalidCharacterStateException;
import com.mycompany.proyectorpg_poo.interfaces.Combatant;
import com.mycompany.proyectorpg_poo.interfaces.DamageType;

/**
 * Enemigo resistente: recibe la mitad del daño de los ataques físicos.
 *
 * @author LeoMija
 */
public class Skeleton extends Enemy {
    private static final long serialVersionUID = 1L;

    public Skeleton(int level) {
        super("Skeleton", level,
                60 + (level - 1) * 10,  // vida
                20 + (level - 1) * 2,   // ataque
                8 + (level - 1),        // defensa
                35 * level,             // experiencia
                15 * level);            // oro
    }

    @Override
    public void attack(Combatant target) throws InvalidCharacterStateException {
        checkCanAttack(target);
        turnCount++;

        System.out.println(name + " golpea con su espada oxidada.");
        target.receiveDamage(attack, DamageType.PHYSICAL);
    }

    // los huesos aguantan los golpes, pero no la magia
    @Override
    protected int calculateDamage(int damage, DamageType type) {
        int finalDamage = super.calculateDamage(damage, type);
        if (type == DamageType.PHYSICAL) {
            finalDamage = finalDamage / 2;
        }
        return finalDamage;
    }

    @Override
    public String getEnemyType() {
        return "Skeleton";
    }
}
