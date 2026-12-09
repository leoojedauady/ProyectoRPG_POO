package com.mycompany.proyectorpg_poo.model.enemies;

import com.mycompany.proyectorpg_poo.InvalidCharacterStateException;
import com.mycompany.proyectorpg_poo.interfaces.Combatant;
import com.mycompany.proyectorpg_poo.interfaces.DamageType;

/**
 * Jefe: cada 3 turnos lanza fuego que hace el doble de daño.
 *
 * @author LeoMija
 */
public class Dragon extends Enemy {
    private static final long serialVersionUID = 1L;

    public Dragon(int level) {
        super("Dragon", level,
                200 + (level - 1) * 10, // vida
                35 + (level - 1) * 2,   // ataque
                15 + (level - 1),       // defensa
                150 * level,            // experiencia
                100 * level);           // oro
    }

    @Override
    public void attack(Combatant target) throws InvalidCharacterStateException {
        checkCanAttack(target);
        turnCount++;

        if (turnCount % 3 == 0) {
            System.out.println(name + " lanza fuego!");
            target.receiveDamage(attack * 2, DamageType.MAGIC);
        } else {
            System.out.println(name + " ataca con sus garras.");
            target.receiveDamage(attack, DamageType.PHYSICAL);
        }
    }

    @Override
    public String getEnemyType() {
        return "Dragon";
    }
}
