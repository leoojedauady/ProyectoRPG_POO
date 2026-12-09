package com.mycompany.proyectorpg_poo;

import java.io.Serializable;

/**
 * Guarda todo el estado del juego en un solo objeto para poder serializarlo.
 *
 * @author LeoMija
 */
public class GameState implements Serializable {
    private static final long serialVersionUID = 1L;

    private Repository<Character> characters;
    private Repository<Quest> quests;
    private Character player;          // el personaje con el que se juega
    private String currentLocation;    // nombre del lugar actual

    public GameState() {
        this.characters = new Repository<>();
        this.quests = new Repository<>();
    }

    public Repository<Character> getCharacters() {
        return characters;
    }

    public Repository<Quest> getQuests() {
        return quests;
    }

    public Character getPlayer() {
        return player;
    }

    public void setPlayer(Character player) {
        this.player = player;
    }

    public String getCurrentLocation() {
        return currentLocation;
    }

    public void setCurrentLocation(String currentLocation) {
        this.currentLocation = currentLocation;
    }
}
