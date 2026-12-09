/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.mycompany.proyectorpg_poo.view;

import com.mycompany.proyectorpg_poo.Character;
import com.mycompany.proyectorpg_poo.Consumable;
import com.mycompany.proyectorpg_poo.InvalidCharacterStateException;
import com.mycompany.proyectorpg_poo.Item;
import com.mycompany.proyectorpg_poo.ItemNotFoundException;
import com.mycompany.proyectorpg_poo.Potion;
import com.mycompany.proyectorpg_poo.controller.GameController;
import com.mycompany.proyectorpg_poo.model.enemies.Enemy;
import com.mycompany.proyectorpg_poo.model.world.Location;
import com.mycompany.proyectorpg_poo.patterns.observer.GameEvent;
import com.mycompany.proyectorpg_poo.patterns.observer.GameObserver;
import com.mycompany.proyectorpg_poo.patterns.strategy.AttackStrategy;
import com.mycompany.proyectorpg_poo.systems.CombatSystem;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * Pestaña para explorar los lugares y pelear contra los enemigos.
 *
 * @author LeoMija
 */
public class AdventurePanel extends javax.swing.JPanel implements GameObserver {

    private GameController controller;
    private MainFrame mainFrame;
    private List<Item> usableItems = new ArrayList<>(); // pociones y consumibles del combo

    /**
     * Creates new form AdventurePanel
     */
    public AdventurePanel(GameController controller, MainFrame mainFrame) {
        initComponents();
        this.controller = controller;
        this.mainFrame = mainFrame;

        for (Location location : controller.getWorld().getLocations()) {
            cmbLocation.addItem(location.getName());
        }
        refreshData();
    }

    // OBSERVER: la interfaz también escucha los eventos del juego y los pone en el registro
    @Override
    public void onGameEvent(GameEvent event) {
        txtLog.append(event.getMessage() + "\n");
    }

    public void refreshData() {
        cmbPlayer.removeAllItems();
        for (Character character : controller.getCharacters()) {
            cmbPlayer.addItem(character);
        }
        if (controller.getPlayer() != null) {
            cmbPlayer.setSelectedItem(controller.getPlayer());
        }
        if (controller.getCurrentLocation() != null) {
            cmbLocation.setSelectedItem(controller.getCurrentLocation().getName());
        }
        showLocationInfo();
        refreshCombat();
    }

    private void showLocationInfo() {
        int index = cmbLocation.getSelectedIndex();
        if (index == -1) {
            return;
        }
        Location location = controller.getWorld().getLocations().get(index);
        txtLocationInfo.setText(location.getDescription()
                + "\nDificultad: " + location.getDifficulty()
                + "\nMisión relacionada: " + location.getRelatedQuest());
    }

    private void fillStrategies() {
        cmbStrategy.removeAllItems();
        Character player = (Character) cmbPlayer.getSelectedItem();
        if (player == null) {
            return;
        }
        for (AttackStrategy strategy : player.getAvailableStrategies()) {
            cmbStrategy.addItem(strategy);
        }
    }

    // actualiza la tabla de enemigos, la vida del jugador y los objetos que se pueden usar
    private void refreshCombat() {
        DefaultTableModel model = (DefaultTableModel) tblEnemies.getModel();
        model.setRowCount(0);
        cmbItem.removeAllItems();
        usableItems.clear();

        CombatSystem combat = controller.getCombat();
        boolean active = combat != null && !combat.isFinished();
        btnAttack.setEnabled(active);
        btnDefend.setEnabled(active);
        btnUseItem.setEnabled(active);
        btnExplore.setEnabled(!active);
        cmbPlayer.setEnabled(!active);
        cmbLocation.setEnabled(!active);

        if (combat == null) {
            lblPlayerStatus.setText("Sin combate");
            return;
        }

        for (Enemy enemy : combat.getEnemies()) {
            model.addRow(new Object[]{enemy.toString(), enemy.getHealth() + "/" + enemy.getMaxHealth()});
        }

        Character player = combat.getPlayer();
        lblPlayerStatus.setText(player.getName() + " - Vida: " + player.getHealth() + "/" + player.getMaxHealth()
                + " - " + player.getSpecificInfo());

        for (Item item : player.getInventory().getItems()) {
            if (item instanceof Potion || item instanceof Consumable) {
                usableItems.add(item);
                cmbItem.addItem(item.getName());
            }
        }
    }

    // después de cada acción: daño recibido y si ya terminó el combate
    private void afterTurn(int healthBefore) {
        CombatSystem combat = controller.getCombat();
        Character player = combat.getPlayer();

        if (!combat.isFinished()) {
            int damage = healthBefore - player.getHealth();
            if (damage > 0) {
                txtLog.append("Los enemigos le hicieron " + damage + " de daño a " + player.getName() + ".\n");
            }
        } else if (combat.isPlayerWinner()) {
            txtLog.append("¡Ganaste el combate!\n");
            Item item = controller.collectReward();
            if (item != null) {
                txtLog.append("Encontraste: " + item.getName() + "\n");
            } else {
                txtLog.append("El inventario está lleno, no pudiste agarrar el objeto.\n");
            }
            mainFrame.addInfo(player.getName() + " ganó un combate. No olvides guardar la partida.");
        } else {
            txtLog.append("Perdiste el combate. Vuelves con la mitad de vida y pierdes la mitad del oro.\n");
            mainFrame.addInfo(player.getName() + " perdió un combate.");
        }
        refreshCombat();
    }

    private void showWarning(String message) {
        JOptionPane.showMessageDialog(this, message, "Aviso", JOptionPane.WARNING_MESSAGE);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlExplore = new javax.swing.JPanel();
        pnlSelect = new javax.swing.JPanel();
        lblPlayer = new javax.swing.JLabel();
        cmbPlayer = new javax.swing.JComboBox<>();
        lblLocation = new javax.swing.JLabel();
        cmbLocation = new javax.swing.JComboBox<>();
        btnExplore = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtLocationInfo = new javax.swing.JTextArea();
        pnlCombat = new javax.swing.JPanel();
        lblPlayerStatus = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblEnemies = new javax.swing.JTable();
        pnlActions = new javax.swing.JPanel();
        lblStrategy = new javax.swing.JLabel();
        cmbStrategy = new javax.swing.JComboBox<>();
        btnAttack = new javax.swing.JButton();
        btnDefend = new javax.swing.JButton();
        lblItem = new javax.swing.JLabel();
        cmbItem = new javax.swing.JComboBox<>();
        btnUseItem = new javax.swing.JButton();
        pnlLog = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        txtLog = new javax.swing.JTextArea();

        setLayout(new java.awt.BorderLayout());

        pnlExplore.setBorder(javax.swing.BorderFactory.createTitledBorder("Exploración"));
        pnlExplore.setLayout(new java.awt.BorderLayout());

        pnlSelect.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        lblPlayer.setText("Personaje:");
        pnlSelect.add(lblPlayer);

        cmbPlayer.setPreferredSize(new java.awt.Dimension(180, 26));
        cmbPlayer.addActionListener(this::cmbPlayerActionPerformed);
        pnlSelect.add(cmbPlayer);

        lblLocation.setText("Lugar:");
        pnlSelect.add(lblLocation);

        cmbLocation.setPreferredSize(new java.awt.Dimension(180, 26));
        cmbLocation.addActionListener(this::cmbLocationActionPerformed);
        pnlSelect.add(cmbLocation);

        btnExplore.setText("Explorar");
        btnExplore.addActionListener(this::btnExploreActionPerformed);
        pnlSelect.add(btnExplore);

        pnlExplore.add(pnlSelect, java.awt.BorderLayout.NORTH);

        txtLocationInfo.setEditable(false);
        txtLocationInfo.setColumns(20);
        txtLocationInfo.setRows(3);
        jScrollPane1.setViewportView(txtLocationInfo);

        pnlExplore.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        add(pnlExplore, java.awt.BorderLayout.NORTH);

        pnlCombat.setBorder(javax.swing.BorderFactory.createTitledBorder("Combate"));
        pnlCombat.setLayout(new java.awt.BorderLayout());

        lblPlayerStatus.setText("Sin combate");
        pnlCombat.add(lblPlayerStatus, java.awt.BorderLayout.NORTH);

        tblEnemies.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Enemigo", "Vida"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(tblEnemies);

        pnlCombat.add(jScrollPane2, java.awt.BorderLayout.CENTER);

        pnlActions.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        lblStrategy.setText("Estrategia:");
        pnlActions.add(lblStrategy);

        cmbStrategy.setPreferredSize(new java.awt.Dimension(130, 26));
        pnlActions.add(cmbStrategy);

        btnAttack.setText("Atacar");
        btnAttack.addActionListener(this::btnAttackActionPerformed);
        pnlActions.add(btnAttack);

        btnDefend.setText("Defender");
        btnDefend.addActionListener(this::btnDefendActionPerformed);
        pnlActions.add(btnDefend);

        lblItem.setText("Objeto:");
        pnlActions.add(lblItem);

        cmbItem.setPreferredSize(new java.awt.Dimension(150, 26));
        pnlActions.add(cmbItem);

        btnUseItem.setText("Usar objeto");
        btnUseItem.addActionListener(this::btnUseItemActionPerformed);
        pnlActions.add(btnUseItem);

        pnlCombat.add(pnlActions, java.awt.BorderLayout.SOUTH);

        add(pnlCombat, java.awt.BorderLayout.CENTER);

        pnlLog.setBorder(javax.swing.BorderFactory.createTitledBorder("Registro de eventos"));
        pnlLog.setLayout(new java.awt.BorderLayout());

        txtLog.setEditable(false);
        txtLog.setColumns(20);
        txtLog.setRows(5);
        jScrollPane3.setViewportView(txtLog);

        pnlLog.add(jScrollPane3, java.awt.BorderLayout.CENTER);

        add(pnlLog, java.awt.BorderLayout.SOUTH);
    }// </editor-fold>//GEN-END:initComponents

    private void cmbPlayerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbPlayerActionPerformed
        fillStrategies();
    }//GEN-LAST:event_cmbPlayerActionPerformed

    private void cmbLocationActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbLocationActionPerformed
        showLocationInfo();
    }//GEN-LAST:event_cmbLocationActionPerformed

    private void btnExploreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExploreActionPerformed
        Character player = (Character) cmbPlayer.getSelectedItem();
        if (player == null) {
            showWarning("Primero registra un personaje en la pestaña Personajes.");
            return;
        }

        Location location = controller.getWorld().getLocations().get(cmbLocation.getSelectedIndex());
        controller.setPlayer(player);
        controller.travelTo(location);

        try {
            CombatSystem combat = controller.explore();
            txtLog.append("¡Aparecieron enemigos! " + combat.getEnemies() + "\n");
            mainFrame.addInfo(player.getName() + " exploró " + location.getName() + ".");
        } catch (InvalidCharacterStateException e) {
            showWarning(e.getMessage());
        }
        refreshCombat();
    }//GEN-LAST:event_btnExploreActionPerformed

    private void btnAttackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAttackActionPerformed
        CombatSystem combat = controller.getCombat();
        int row = tblEnemies.getSelectedRow();
        if (row == -1) {
            showWarning("Selecciona un enemigo de la tabla.");
            return;
        }

        Enemy target = combat.getEnemies().get(row);
        Character player = combat.getPlayer();
        AttackStrategy strategy = (AttackStrategy) cmbStrategy.getSelectedItem();
        player.setAttackStrategy(strategy);

        int healthBefore = player.getHealth();
        try {
            combat.attack(target);
            txtLog.append(player.getName() + " usó " + strategy.getName() + ". " + target.getName()
                    + ": " + target.getHealth() + "/" + target.getMaxHealth() + "\n");
            afterTurn(healthBefore);
        } catch (InvalidCharacterStateException e) {
            showWarning(e.getMessage());
        }
    }//GEN-LAST:event_btnAttackActionPerformed

    private void btnDefendActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDefendActionPerformed
        Character player = controller.getCombat().getPlayer();
        int healthBefore = player.getHealth();
        try {
            controller.getCombat().defend();
            txtLog.append(player.getName() + " se defendió.\n");
            afterTurn(healthBefore);
        } catch (InvalidCharacterStateException e) {
            showWarning(e.getMessage());
        }
    }//GEN-LAST:event_btnDefendActionPerformed

    private void btnUseItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUseItemActionPerformed
        int index = cmbItem.getSelectedIndex();
        if (index == -1) {
            showWarning("No tienes pociones ni consumibles.");
            return;
        }

        Item item = usableItems.get(index);
        Character player = controller.getCombat().getPlayer();
        int healthBefore = player.getHealth();
        try {
            controller.getCombat().useItem(item);
            txtLog.append(player.getName() + " usó " + item.getName() + ".\n");
            afterTurn(healthBefore);
        } catch (InvalidCharacterStateException | ItemNotFoundException e) {
            showWarning(e.getMessage());
        }
    }//GEN-LAST:event_btnUseItemActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAttack;
    private javax.swing.JButton btnDefend;
    private javax.swing.JButton btnExplore;
    private javax.swing.JButton btnUseItem;
    private javax.swing.JComboBox<String> cmbItem;
    private javax.swing.JComboBox<String> cmbLocation;
    private javax.swing.JComboBox<Character> cmbPlayer;
    private javax.swing.JComboBox<AttackStrategy> cmbStrategy;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel lblItem;
    private javax.swing.JLabel lblLocation;
    private javax.swing.JLabel lblPlayer;
    private javax.swing.JLabel lblPlayerStatus;
    private javax.swing.JLabel lblStrategy;
    private javax.swing.JPanel pnlActions;
    private javax.swing.JPanel pnlCombat;
    private javax.swing.JPanel pnlExplore;
    private javax.swing.JPanel pnlLog;
    private javax.swing.JPanel pnlSelect;
    private javax.swing.JTable tblEnemies;
    private javax.swing.JTextArea txtLocationInfo;
    private javax.swing.JTextArea txtLog;
    // End of variables declaration//GEN-END:variables
}
