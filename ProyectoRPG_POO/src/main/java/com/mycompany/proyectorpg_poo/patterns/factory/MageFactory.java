package com.mycompany.proyectorpg_poo.patterns.factory;

import com.mycompany.proyectorpg_poo.Character;
import com.mycompany.proyectorpg_poo.Mage;

/**
 * Fábrica que crea personajes de tipo Mage.
 *
 * @author LeoMija
 */
public class MageFactory extends CharacterFactory {

    @Override
    public Character createCharacter(String name, int maxHealth) {
        return new Mage(name, 1, maxHealth);
    }
}
