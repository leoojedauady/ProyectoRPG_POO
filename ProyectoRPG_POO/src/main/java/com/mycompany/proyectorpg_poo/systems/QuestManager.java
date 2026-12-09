package com.mycompany.proyectorpg_poo.systems;

import com.mycompany.proyectorpg_poo.Character;
import com.mycompany.proyectorpg_poo.InvalidQuestOperationException;
import com.mycompany.proyectorpg_poo.Quest;
import com.mycompany.proyectorpg_poo.QuestObjective;
import com.mycompany.proyectorpg_poo.Repository;
import com.mycompany.proyectorpg_poo.Status;
import com.mycompany.proyectorpg_poo.model.quests.ObjectiveType;
import com.mycompany.proyectorpg_poo.patterns.observer.GameEvent;
import com.mycompany.proyectorpg_poo.patterns.observer.GameEventManager;

/**
 * Actualiza el progreso de las misiones y las completa.
 *
 * @author LeoMija
 */
public class QuestManager {

    private Repository<Quest> quests;
    private ExperienceSystem experienceSystem;
    private GameEventManager eventManager;

    public QuestManager(Repository<Quest> quests, ExperienceSystem experienceSystem, GameEventManager eventManager) {
        this.quests = quests;
        this.experienceSystem = experienceSystem;
        this.eventManager = eventManager;
    }

    // solo avanzan las misiones en progreso; si ya se cumplieron todos los objetivos se completa sola
    public void registerProgress(ObjectiveType type, String target) {
        for (Quest quest : quests.getAll()) {
            if (quest.getStatus() != Status.IN_PROGRESS) {
                continue;
            }

            for (QuestObjective objective : quest.getObjectives()) {
                if (!objective.isCompleted() && objective.matches(type, target)) {
                    objective.updateProgress(1);
                }
            }

            if (quest.isCompleted()) {
                try {
                    completeQuest(quest);
                } catch (InvalidQuestOperationException e) {
                    System.out.println(e.getMessage());
                }
            }
        }
    }

    // el oro lo da Quest.completeQuest() y aquí se da la experiencia
    public void completeQuest(Quest quest) throws InvalidQuestOperationException {
        quest.completeQuest();

        for (Character character : quest.getParticipants()) {
            experienceSystem.addExperience(character, quest.getExperienceReward());
        }

        eventManager.notify(new GameEvent(GameEvent.Type.QUEST_COMPLETED, quest.getName(),
                "Misión completada: " + quest.getName()));
    }
}
