package com.mycompany.proyectorpg_poo.patterns.observer;

/**
 * Patrón Observer: las clases que quieren enterarse de los eventos del juego.
 *
 * @author LeoMija
 */
public interface GameObserver {

    void onGameEvent(GameEvent event);
}
