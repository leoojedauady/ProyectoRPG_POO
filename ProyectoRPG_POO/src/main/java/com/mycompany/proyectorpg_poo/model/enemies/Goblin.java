package com.mycompany.proyectorpg_poo.model.enemies;

import com.mycompany.proyectorpg_poo.InvalidCharacterStateException;
import com.mycompany.proyectorpg_poo.interfaces.Combatant;
import com.mycompany.proyectorpg_poo.interfaces.DamageType;

/**
 * Enemigo débil pero rápido: cada tercer turno ataca dos veces.
 *
 * @author LeoMija
 */
public class Goblin extends Enemy {
    private static final long serialVersionUID = 1L;

    public Goblin(int level) {
        super("Goblin", level,
                40 + (level - 1) * 10,  // vida
                15 + (level - 1) * 2,   // ataque
                2 + (level - 1),        // defensa
                20 * level,             // experiencia
                10 * level);            // oro
    }

    @Override
    public void attack(Combatant target) throws InvalidCharacterStateException {
        checkCanAttack(target);
        turnCount++;

        System.out.println(name + " ataca con su daga.");
        target.receiveDamage(attack, DamageType.PHYSICAL);

        if (turnCount % 3 == 0 && target.isAlive()) {
            System.out.println(name + " es rápido y ataca otra vez.");
            target.receiveDamage(attack, DamageType.PHYSICAL);
        }
    }

    @Override
    public String getEnemyType() {
        return "Goblin";
    }
}
