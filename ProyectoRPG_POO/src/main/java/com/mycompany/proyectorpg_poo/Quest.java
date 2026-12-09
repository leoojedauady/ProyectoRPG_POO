/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectorpg_poo;

/**
 *
 * @author LeoMija
 */
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Quest implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String name;
    private String description;
    private Difficulty difficulty;
    private Status status;
    private int experienceReward;
    private int goldReward;

    // AGREGACIÓN
    private List<Character> participants;

    private List<QuestObjective> objectives;

    public Quest(int id, String name, String description,
                 Difficulty difficulty,
                 int experienceReward, int goldReward) {

        this.id = id;
        this.name = name;
        this.description = description;
        this.difficulty = difficulty;
        this.experienceReward = experienceReward;
        this.goldReward = goldReward;

        this.status = Status.AVAILABLE;
        this.participants = new ArrayList<>();
        this.objectives = new ArrayList<>();
    }

    public void addParticipant(Character character) throws InvalidQuestOperationException {
        if (character == null) {
            throw new InvalidQuestOperationException("No se especificó un personaje para la misión.");
        }
        if (isFinished()) {
            throw new InvalidQuestOperationException("No se pueden agregar participantes a una misión con estado " + status + ".");
        }
        if (participants.contains(character)) {
            throw new InvalidQuestOperationException(character.getName() + " ya participa en la misión '" + name + "'.");
        }

        participants.add(character);
        status = Status.IN_PROGRESS;

        System.out.println(character.getName() +
                " se unió a la misión.");
    }

    // solo se quita de la lista, el personaje sigue existiendo (agregación)
    public void removeParticipant(Character character) throws InvalidQuestOperationException {
        if (isFinished()) {
            throw new InvalidQuestOperationException("No se pueden quitar participantes de una misión con estado " + status + ".");
        }
        if (!participants.remove(character)) {
            throw new InvalidQuestOperationException("El personaje no participa en la misión '" + name + "'.");
        }

        if (participants.isEmpty()) {
            status = Status.AVAILABLE;
        }

        System.out.println(character.getName() +
                " abandonó la misión.");
    }

    public boolean isFinished() {
        return status == Status.COMPLETED || status == Status.FAILED;
    }

    public void showParticipants() {
        System.out.println("\nParticipantes:");

        for (Character character : participants) {
            System.out.println("- " + character.getName());
        }
    }

    public void addObjective(QuestObjective objective) {
        if (objective != null) {
            objectives.add(objective);
        }
    }

    public void updateQuestStatus() {
        if (isCompleted()) {
            status = Status.COMPLETED;
        }
    }

    public boolean isCompleted() {
        if (objectives.isEmpty()) {
            return false;
        }

        for (QuestObjective objective : objectives) {
            if (!objective.isCompleted()) {
                return false;
            }
        }

        return true;
    }

    public void completeQuest() throws InvalidQuestOperationException {
        if (status != Status.IN_PROGRESS) {
            throw new InvalidQuestOperationException("Solo se puede completar una misión en progreso. Estado actual: " + status + ".");
        }
        if (!objectives.isEmpty() && !isCompleted()) {
            throw new InvalidQuestOperationException("La misión todavía tiene objetivos pendientes.");
        }

        status = Status.COMPLETED;
        giveRewards();
    }

    public void failQuest() throws InvalidQuestOperationException {
        if (isFinished()) {
            throw new InvalidQuestOperationException("La misión ya terminó con estado " + status + ".");
        }

        status = Status.FAILED;
        System.out.println("La misión '" + name + "' ha fallado.");
    }

    public void giveRewards() {
        for (Character character : participants) {
            character.receiveGold(goldReward);
        }

        System.out.println("Recompensas entregadas.");
        System.out.println("Experiencia: " + experienceReward);
        System.out.println("Oro: " + goldReward);
    }

    public void showObjectives() {
        System.out.println("\nObjetivos:");

        for (QuestObjective objective : objectives) {
            objective.showProgress();
        }
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public Status getStatus() {
        return status;
    }

    public int getExperienceReward() {
        return experienceReward;
    }

    public int getGoldReward() {
        return goldReward;
    }

    public List<Character> getParticipants() {
        return new ArrayList<>(participants);
    }

    public List<QuestObjective> getObjectives() {
        return new ArrayList<>(objectives);
    }
}