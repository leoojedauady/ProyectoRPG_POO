package com.mycompany.proyectorpg_poo.patterns.observer;

/**
 * Algo que pasó en el juego. target es el tipo de enemigo o el nombre del lugar.
 *
 * @author LeoMija
 */
public class GameEvent {

    public enum Type {
        ENEMY_DEFEATED, PLAYER_DEFEATED, LEVEL_UP, QUEST_COMPLETED, LOCATION_REACHED
    }

    private Type type;
    private String target;
    private String message;

    public GameEvent(Type type, String target, String message) {
        this.type = type;
        this.target = target;
        this.message = message;
    }

    public Type getType() {
        return type;
    }

    public String getTarget() {
        return target;
    }

    public String getMessage() {
        return message;
    }
}
