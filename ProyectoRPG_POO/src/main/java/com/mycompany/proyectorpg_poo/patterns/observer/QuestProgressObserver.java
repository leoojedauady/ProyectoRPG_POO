package com.mycompany.proyectorpg_poo.patterns.observer;

import com.mycompany.proyectorpg_poo.model.quests.ObjectiveType;
import com.mycompany.proyectorpg_poo.systems.QuestManager;

/**
 * Actualiza el progreso de las misiones cuando se derrota un enemigo o se llega a un lugar.
 *
 * @author LeoMija
 */
public class QuestProgressObserver implements GameObserver {

    private QuestManager questManager;

    public QuestProgressObserver(QuestManager questManager) {
        this.questManager = questManager;
    }

    @Override
    public void onGameEvent(GameEvent event) {
        if (event.getType() == GameEvent.Type.ENEMY_DEFEATED) {
            questManager.registerProgress(ObjectiveType.DEFEAT_ENEMY, event.getTarget());
        } else if (event.getType() == GameEvent.Type.LOCATION_REACHED) {
            questManager.registerProgress(ObjectiveType.REACH_LOCATION, event.getTarget());
        }
    }
}
