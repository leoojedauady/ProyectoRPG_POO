package com.mycompany.proyectorpg_poo.patterns.strategy;

import com.mycompany.proyectorpg_poo.Character;
import com.mycompany.proyectorpg_poo.InvalidCharacterStateException;
import com.mycompany.proyectorpg_poo.interfaces.Combatant;
import java.io.Serializable;

/**
 * Patrón Strategy: define cómo ataca un personaje.
 * Es Serializable porque el personaje guarda su estrategia en la partida.
 *
 * @author LeoMija
 */
public interface AttackStrategy extends Serializable {

    void execute(Character attacker, Combatant target) throws InvalidCharacterStateException;

    String getName();
}
