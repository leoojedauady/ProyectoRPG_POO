package com.mycompany.proyectorpg_poo.interfaces;

import com.mycompany.proyectorpg_poo.InvalidCharacterStateException;

/**
 * Lo que tienen en común los personajes y los enemigos para poder pelear.
 *
 * @author LeoMija
 */
public interface Combatant {

    String getName();

    int getHealth();

    int getMaxHealth();

    boolean isAlive();

    /**
     * Recibe daño de un ataque.
     *
     * @param damage Cantidad de daño.
     * @param type Tipo de daño (físico o mágico).
     * @throws InvalidCharacterStateException Si ya está derrotado.
     */
    void receiveDamage(int damage, DamageType type) throws InvalidCharacterStateException;
}
