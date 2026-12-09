package com.mycompany.proyectorpg_poo.systems;

import com.mycompany.proyectorpg_poo.Character;

/**
 * Se encarga de la experiencia y de subir de nivel.
 *
 * Fórmula: experiencia para subir = 100 x nivel actual.
 * La experiencia que sobra pasa al siguiente nivel.
 *
 * @author LeoMija
 */
public class ExperienceSystem {

    public int getExperienceToNextLevel(int level) {
        return 100 * level;
    }

    /**
     * Da experiencia a un personaje y lo sube de nivel las veces que haga falta.
     *
     * @param character Personaje que recibe la experiencia.
     * @param amount Cantidad de experiencia.
     * @return Cuántos niveles subió.
     */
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
