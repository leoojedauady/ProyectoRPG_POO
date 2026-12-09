package com.mycompany.proyectorpg_poo;

import com.mycompany.proyectorpg_poo.model.quests.ObjectiveType;
import java.io.Serializable;

/**
 *
 * @author LeoMija
 */
public class QuestObjective implements Serializable {
    private static final long serialVersionUID = 1L;

    private String description;
    private int targetAmount;
    private int currentAmount;
    private boolean completed;
    private ObjectiveType type;
    private String target; // tipo de enemigo o nombre del lugar

    public QuestObjective(String description, int targetAmount) {
        this.description = description;
        this.targetAmount = targetAmount;
        this.currentAmount = 0;
        this.completed = false;
    }

    public QuestObjective(String description, ObjectiveType type, String target, int targetAmount) {
        this(description, targetAmount);
        this.type = type;
        this.target = target;
    }

    public boolean matches(ObjectiveType type, String target) {
        return this.type == type && this.target != null && this.target.equalsIgnoreCase(target);
    }

    public void updateProgress(int amount) {
        if (amount > 0) {
            currentAmount += amount;

            if (currentAmount >= targetAmount) {
                currentAmount = targetAmount;
                completed = true;
            }
        }
    }

    public boolean isCompleted() {
        return completed;
    }

    public String getDescription() {
        return description;
    }

    public String getProgress() {
        return currentAmount + "/" + targetAmount;
    }

    public void showProgress() {
        System.out.println(description + ": " +
                currentAmount + "/" + targetAmount);
    }
}
