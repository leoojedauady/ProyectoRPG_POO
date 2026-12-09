/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectorpg_poo.controller;

import com.mycompany.proyectorpg_poo.Accessory;
import com.mycompany.proyectorpg_poo.Armor;
import com.mycompany.proyectorpg_poo.Character;
import com.mycompany.proyectorpg_poo.Consumable;
import com.mycompany.proyectorpg_poo.InvalidCharacterStateException;
import com.mycompany.proyectorpg_poo.Inventory;
import com.mycompany.proyectorpg_poo.InventoryFullException;
import com.mycompany.proyectorpg_poo.Item;
import com.mycompany.proyectorpg_poo.ItemNotFoundException;
import com.mycompany.proyectorpg_poo.Potion;
import com.mycompany.proyectorpg_poo.Repository;
import com.mycompany.proyectorpg_poo.Weapon;
import java.util.List;

/**
 *
 * @author LeoMija
 */
public class InventoryController {

    private final Repository<Character> characters;

    public InventoryController(Repository<Character> characters) {
        this.characters = characters;
    }

    public List<Character> getCharacters() {
        return characters.getAll();
    }

    public List<Item> getItems(Character character) {
        return character.getInventory().getItems();
    }

    public void addWeapon(Character character, String name, double weight, int value,
            int damage, String weaponType) throws InventoryFullException {
        addItem(character, new Weapon(getNextItemId(), name, weight, value, damage, weaponType));
    }

    public void addArmor(Character character, String name, double weight, int value,
            int defense, String armorType) throws InventoryFullException {
        addItem(character, new Armor(getNextItemId(), name, weight, value, defense, armorType));
    }

    public void addPotion(Character character, String name, int value,
            String effectType, int effectValue) throws InventoryFullException {
        addItem(character, new Potion(getNextItemId(), name, value, effectType, effectValue));
    }

    public void addAccessory(Character character, String name, int value, int bonusHealth,
            int bonusMana, int bonusStrength, int bonusDefense) throws InventoryFullException {
        addItem(character, new Accessory(getNextItemId(), name, value, bonusHealth, bonusMana, bonusStrength, bonusDefense));
    }

    public void addConsumable(Character character, String name, int value, String effect)
            throws InventoryFullException {
        addItem(character, new Consumable(getNextItemId(), name, value, effect));
    }

    // si el objeto estaba equipado se desequipa solo
    public void removeItem(Character character, Item item) throws ItemNotFoundException {
        character.removeItem(item);
    }

    public void equipItem(Character character, Item item)
            throws ItemNotFoundException, InvalidCharacterStateException {
        character.equipItem(item);
    }

    public void unequipItem(Character character, Item item) throws InvalidCharacterStateException {
        character.unequipItem(item);
    }

    public boolean isEquipped(Character character, Item item) {
        return character.isEquipped(item);
    }

    public String getSummary(Character character) {
        Inventory inventory = character.getInventory();
        return "Objetos: " + inventory.getItemCount() + "/" + inventory.getCapacity()
                + "   |   Peso: " + Math.round(inventory.getWeight() * 10) / 10.0 + "/" + inventory.getMaxWeight()
                + "   |   Oro: " + inventory.getGold();
    }

    private void addItem(Character character, Item item) throws InventoryFullException {
        character.receiveItem(item);
    }

    // se busca el id más alto entre todos los inventarios para que no se repitan
    // después de cargar una partida
    private int getNextItemId() {
        int max = 0;
        for (Character character : characters.getAll()) {
            for (Item item : character.getInventory().getItems()) {
                if (item.getId() > max) {
                    max = item.getId();
                }
            }
        }
        return max + 1;
    }
}
