package com.mycompany.proyectorpg_poo.patterns.factory;

import com.mycompany.proyectorpg_poo.Character;
import com.mycompany.proyectorpg_poo.Archer;

/**
 * Fábrica que crea personajes de tipo Archer.
 *
 * @author LeoMija
 */
public class ArcherFactory extends CharacterFactory {

    @Override
    public Character createCharacter(String name, int level, int maxHealth) {
        return new Archer(name, level, maxHealth);
    }
}
