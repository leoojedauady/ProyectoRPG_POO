package com.mycompany.proyectorpg_poo.systems;

import com.mycompany.proyectorpg_poo.Armor;
import com.mycompany.proyectorpg_poo.InvalidCharacterStateException;
import com.mycompany.proyectorpg_poo.Item;
import com.mycompany.proyectorpg_poo.Weapon;
import java.io.Serializable;

/**
 * Guarda el arma y la armadura que tiene equipadas un personaje.
 * Los objetos equipados se quedan en el inventario.
 *
 * @author LeoMija
 */
public class EquipmentManager implements Serializable {
    private static final long serialVersionUID = 1L;

    private Weapon weapon;
    private Armor armor;

    // si ya había algo equipado en ese espacio se reemplaza
    public void equip(Item item) throws InvalidCharacterStateException {
        if (item instanceof Weapon) {
            weapon = (Weapon) item;
        } else if (item instanceof Armor) {
            armor = (Armor) item;
        } else {
            throw new InvalidCharacterStateException("Solo se pueden equipar armas y armaduras.");
        }
    }

    // regresa false si el objeto no estaba equipado
    public boolean unequip(Item item) {
        if (item != null && item == weapon) {
            weapon = null;
            return true;
        }
        if (item != null && item == armor) {
            armor = null;
            return true;
        }
        return false;
    }

    public boolean isEquipped(Item item) {
        return item != null && (item == weapon || item == armor);
    }

    public int getWeaponDamage() {
        if (weapon != null) {
            return weapon.calculateDamage();
        }
        return 0;
    }

    public int getArmorDefense() {
        if (armor != null) {
            return armor.calculateDefense();
        }
        return 0;
    }

    public Weapon getWeapon() {
        return weapon;
    }

    public Armor getArmor() {
        return armor;
    }
}
