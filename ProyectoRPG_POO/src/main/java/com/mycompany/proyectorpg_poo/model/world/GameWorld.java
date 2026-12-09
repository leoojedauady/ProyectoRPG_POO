package com.mycompany.proyectorpg_poo.model.world;

import com.mycompany.proyectorpg_poo.Difficulty;
import com.mycompany.proyectorpg_poo.patterns.factory.DragonFactory;
import com.mycompany.proyectorpg_poo.patterns.factory.GoblinFactory;
import com.mycompany.proyectorpg_poo.patterns.factory.SkeletonFactory;
import java.util.ArrayList;
import java.util.List;

/**
 * Los lugares del juego (fijos).
 *
 * @author LeoMija
 */
public class GameWorld {

    private List<Location> locations = new ArrayList<>();

    public GameWorld() {
        Location forest = new Location("Bosque", "Un bosque lleno de goblins.", Difficulty.EASY, 1,
                "Poción de vida", "Limpiar el bosque");
        forest.addEnemyFactory(new GoblinFactory());

        Location crypt = new Location("Cripta", "Una cripta oscura con esqueletos.", Difficulty.NORMAL, 2,
                "Espada", "Explorar la cripta");
        crypt.addEnemyFactory(new SkeletonFactory());
        crypt.addEnemyFactory(new GoblinFactory());

        Location mountain = new Location("Montaña del Dragón", "Aquí vive el dragón.", Difficulty.HARD, 1,
                "Armadura", "Matar al dragón");
        mountain.addEnemyFactory(new DragonFactory());

        locations.add(forest);
        locations.add(crypt);
        locations.add(mountain);
    }

    public List<Location> getLocations() {
        return locations;
    }

    public Location getLocation(String name) {
        for (Location location : locations) {
            if (location.getName().equals(name)) {
                return location;
            }
        }
        return null;
    }
}
