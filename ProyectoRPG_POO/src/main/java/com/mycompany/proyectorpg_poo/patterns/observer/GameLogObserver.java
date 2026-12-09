package com.mycompany.proyectorpg_poo.patterns.observer;

import java.util.ArrayList;
import java.util.List;

/**
 * Guarda un registro de todo lo que pasa en el juego.
 *
 * @author LeoMija
 */
public class GameLogObserver implements GameObserver {

    private List<String> log = new ArrayList<>();

    @Override
    public void onGameEvent(GameEvent event) {
        log.add(event.getMessage());
        System.out.println("[LOG] " + event.getMessage());
    }

    public List<String> getLog() {
        return log;
    }
}
