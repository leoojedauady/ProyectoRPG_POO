package com.mycompany.proyectorpg_poo.systems;

import com.mycompany.proyectorpg_poo.Character;

/**
 * Experiencia y subir de nivel.
 * Fórmula: experiencia para subir = 100 x nivel actual. Lo que sobra pasa al siguiente nivel.
 *
 * @author LeoMija
 */
public class ExperienceSystem {

    public int getExperienceToNextLevel(int level) {
        return 100 * level;
    }

    // regresa cuántos niveles subió
    public int addExperience(Character character, int amount) {
        if (amount <= 0) {
            return 0;
        }

        int experience = character.getExperience() + amount;
        int levelsGained = 0;

        while (experience >= getExperienceToNextLevel(character.getLevel())) {
            experience -= getExperienceToNextLevel(character.getLevel());
            character.levelUp();
            levelsGained++;
        }

        character.setExperience(experience);
        System.out.println(character.getName() + " ganó " + amount + " de experiencia. Experiencia: "
                + experience + "/" + getExperienceToNextLevel(character.getLevel()));
        return levelsGained;
    }
}
