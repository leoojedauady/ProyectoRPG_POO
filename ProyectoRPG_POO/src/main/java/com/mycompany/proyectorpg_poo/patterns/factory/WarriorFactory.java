package com.mycompany.proyectorpg_poo.patterns.factory;

import com.mycompany.proyectorpg_poo.Character;
import com.mycompany.proyectorpg_poo.Warrior;

/**
 * Fábrica que crea personajes de tipo Warrior.
 *
 * @author LeoMija
 */
public class WarriorFactory extends CharacterFactory {

    @Override
    public Character createCharacter(String name, int maxHealth) {
        return new Warrior(name, 1, maxHealth);
    }
}
