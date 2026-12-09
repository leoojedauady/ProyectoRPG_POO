package com.mycompany.proyectorpg_poo.patterns.strategy;

import com.mycompany.proyectorpg_poo.Character;
import com.mycompany.proyectorpg_poo.InvalidCharacterStateException;
import com.mycompany.proyectorpg_poo.interfaces.Combatant;
import java.io.Serializable;

/**
 * Patrón Strategy: define cómo ataca (o actúa) un personaje en combate.
 * Es Serializable porque el personaje guarda su estrategia en la partida.
 *
 * @author LeoMija
 */
public interface AttackStrategy extends Serializable {

    /**
     * Ejecuta la acción del personaje.
     *
     * @param attacker Personaje que actúa.
     * @param target Objetivo de la acción.
     * @throws InvalidCharacterStateException Si el personaje no puede usar esta estrategia.
     */
    void execute(Character attacker, Combatant target) throws InvalidCharacterStateException;

    String getName();
}
