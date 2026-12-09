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

    void receiveDamage(int damage) throws InvalidCharacterStateException;
}
