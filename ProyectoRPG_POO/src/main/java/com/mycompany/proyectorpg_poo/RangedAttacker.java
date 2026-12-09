/**
 *
 * @author LeoMija
 */
package com.mycompany.proyectorpg_poo;

/**
 * Personajes que usan flechas. El ataque a distancia está en RangedAttackStrategy.
 */
public interface RangedAttacker {

    boolean hasAmmunition();

    void useArrow();

    // al terminar un combate
    void reload();
}
