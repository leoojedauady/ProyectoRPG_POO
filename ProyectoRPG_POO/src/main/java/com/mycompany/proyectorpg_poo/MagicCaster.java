/**
 *
 * @author LeoMija
 */
package com.mycompany.proyectorpg_poo;

/**
 * Personajes que usan maná. El ataque mágico está en MagicAttackStrategy.
 */
public interface MagicCaster {

    // si tiene maná suficiente para un hechizo
    boolean hasMana();

    void spendMana(int amount);

    // poción de maná
    void addMana(int amount);

    // al terminar un combate
    void restoreMana();
}
