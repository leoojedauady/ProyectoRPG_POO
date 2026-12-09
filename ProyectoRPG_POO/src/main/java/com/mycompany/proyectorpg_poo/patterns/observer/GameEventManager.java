package com.mycompany.proyectorpg_poo.patterns.observer;

import java.util.ArrayList;
import java.util.List;

/**
 * Avisa a todos los observadores cuando pasa un evento.
 * Quien manda el evento no sabe qué observadores hay.
 *
 * @author LeoMija
 */
public class GameEventManager {

    private List<GameObserver> observers = new ArrayList<>();

    public void subscribe(GameObserver observer) {
        observers.add(observer);
    }

    public void unsubscribe(GameObserver observer) {
        observers.remove(observer);
    }

    public void notify(GameEvent event) {
        for (GameObserver observer : observers) {
            observer.onGameEvent(event);
        }
    }
}
