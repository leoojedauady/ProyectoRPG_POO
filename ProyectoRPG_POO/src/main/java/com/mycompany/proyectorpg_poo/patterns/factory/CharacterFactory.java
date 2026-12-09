package com.mycompany.proyectorpg_poo.patterns.factory;

import com.mycompany.proyectorpg_poo.Character;

/**
 * Factory Method para crear personajes.
 * Cada subclase decide qué tipo concreto de personaje se crea, así la interfaz
 * no tiene que hacer new Warrior(), new Mage(), etc.
 *
 * @author LeoMija
 */
public abstract class CharacterFactory {

    public abstract Character createCharacter(String name, int level, int maxHealth);
}
