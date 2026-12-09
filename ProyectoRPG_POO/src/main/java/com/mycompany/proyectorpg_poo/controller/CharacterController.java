/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectorpg_poo.controller;

import com.mycompany.proyectorpg_poo.Character;
import com.mycompany.proyectorpg_poo.InvalidCharacterStateException;
import com.mycompany.proyectorpg_poo.Repository;
import com.mycompany.proyectorpg_poo.patterns.factory.ArcherFactory;
import com.mycompany.proyectorpg_poo.patterns.factory.CharacterFactory;
import com.mycompany.proyectorpg_poo.patterns.factory.MageFactory;
import com.mycompany.proyectorpg_poo.patterns.factory.PriestFactory;
import com.mycompany.proyectorpg_poo.patterns.factory.WarriorFactory;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author LeoMija
 */
public class CharacterController {

    private final Repository<Character> characters;

    // cada tipo de personaje tiene su fábrica
    private final Map<String, CharacterFactory> factories = new HashMap<>();

    public CharacterController(Repository<Character> characters) {
        this.characters = characters;

        factories.put("Warrior", new WarriorFactory());
        factories.put("Mage", new MageFactory());
        factories.put("Archer", new ArcherFactory());
        factories.put("Priest", new PriestFactory());
    }

    public Character registerCharacter(String name, String type, int level, String healthText)
            throws InvalidCharacterStateException {
        if (name == null || name.isBlank()) {
            throw new InvalidCharacterStateException("El personaje debe tener un nombre.");
        }
        if (level < 1 || level > 100) {
            throw new InvalidCharacterStateException("El nivel debe estar entre 1 y 100.");
        }

        int health;
        try {
            health = Integer.parseInt(healthText.trim());
        } catch (NumberFormatException e) {
            throw new InvalidCharacterStateException("Los puntos de salud deben ser un número entero.");
        }
        if (health <= 0) {
            throw new InvalidCharacterStateException("Los puntos de salud deben ser mayores a 0.");
        }

        // la fábrica crea el personaje concreto, aquí no se hace new Warrior(), new Mage(), etc.
        CharacterFactory factory = factories.get(type);
        if (factory == null) {
            throw new InvalidCharacterStateException("Tipo de personaje no válido: " + type);
        }

        Character character = factory.createCharacter(name.trim(), level, health);
        characters.add(character);
        return character;
    }

    public void attack(Character attacker, Character target) throws InvalidCharacterStateException {
        if (attacker == null || target == null) {
            throw new InvalidCharacterStateException("Selecciona un atacante y un objetivo.");
        }
        if (attacker == target) {
            throw new InvalidCharacterStateException(attacker.getName() + " no puede atacarse a sí mismo.");
        }

        attacker.attack(target);
    }

    public List<Character> getCharacters() {
        return characters.getAll();
    }

    public Character getCharacter(int index) {
        return characters.get(index);
    }
}
