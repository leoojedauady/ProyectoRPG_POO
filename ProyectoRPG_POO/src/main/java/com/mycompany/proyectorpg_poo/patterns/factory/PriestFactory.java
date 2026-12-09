package com.mycompany.proyectorpg_poo.patterns.factory;

import com.mycompany.proyectorpg_poo.Character;
import com.mycompany.proyectorpg_poo.Priest;

/**
 * Fábrica que crea personajes de tipo Priest.
 *
 * @author LeoMija
 */
public class PriestFactory extends CharacterFactory {

    @Override
    public Character createCharacter(String name, int maxHealth) {
        return new Priest(name, 1, maxHealth);
    }
}
