package com.mycompany.proyectorpg_poo.model.enemies;

import com.mycompany.proyectorpg_poo.InvalidCharacterStateException;
import com.mycompany.proyectorpg_poo.interfaces.Combatant;

/**
 * Enemigo resistente: tiene más defensa que los demás.
 *
 * @author LeoMija
 */
public class Skeleton extends Enemy {
    private static final long serialVersionUID = 1L;

    public Skeleton(int level) {
        super("Skeleton", level,
                60 + (level - 1) * 10,  // vida
                20 + (level - 1) * 2,   // ataque
                12 + (level - 1),       // defensa
                35 * level,             // experiencia
                15 * level);            // oro
    }

    @Override
    public void attack(Combatant target) throws InvalidCharacterStateException {
        checkCanAttack(target);
        turnCount++;

        System.out.println(name + " golpea con su espada oxidada.");
        target.receiveDamage(attack);
    }

    @Override
    public String getEnemyType() {
        return "Skeleton";
    }
}
