/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.proyectorpg_poo.view;

import com.mycompany.proyectorpg_poo.Character;
import com.mycompany.proyectorpg_poo.GamePersistence;
import com.mycompany.proyectorpg_poo.GameState;
import com.mycompany.proyectorpg_poo.Quest;
import com.mycompany.proyectorpg_poo.controller.CharacterController;
import com.mycompany.proyectorpg_poo.controller.GameController;
import com.mycompany.proyectorpg_poo.controller.InventoryController;
import com.mycompany.proyectorpg_poo.controller.QuestController;
import com.mycompany.proyectorpg_poo.patterns.observer.GameEventManager;
import com.mycompany.proyectorpg_poo.patterns.observer.GameLogObserver;
import com.mycompany.proyectorpg_poo.patterns.observer.QuestProgressObserver;
import com.mycompany.proyectorpg_poo.systems.ExperienceSystem;
import com.mycompany.proyectorpg_poo.systems.QuestManager;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.NotSerializableException;
import java.io.StreamCorruptedException;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

/**
 *
 * @author LeoMija
 */
public class MainFrame extends javax.swing.JFrame {

    private CharacterPanel characterPanel;
    private InventoryPanel inventoryPanel;
    private QuestPanel questPanel;
    private AdventurePanel adventurePanel;

    private GameState gameState;
    private GamePersistence persistence;
    private String currentFile; // archivo de la partida actual (null si no se ha guardado)
    private boolean modified;
    private String saveFolder;  // carpeta que se eligió en Configuración (null = la de siempre)

    private GameEventManager eventManager;
    private ExperienceSystem experienceSystem;
    private QuestManager questManager;
    private GameController gameController;

    /**
     * Creates new form MainFrame
     */
    public MainFrame(String saveFolder) {
        initComponents();
        this.saveFolder = saveFolder;

        // los paneles comparten los mismos repositorios (los del GameState)
        gameState = new GameState();
        persistence = new GamePersistence();

        // OBSERVER: los observadores se enteran de los eventos del juego
        eventManager = new GameEventManager();
        experienceSystem = new ExperienceSystem(eventManager);
        questManager = new QuestManager(gameState.getQuests(), experienceSystem, eventManager);
        eventManager.subscribe(new GameLogObserver());
        eventManager.subscribe(new QuestProgressObserver(questManager));

        InventoryController inventoryController = new InventoryController(gameState.getCharacters());
        gameController = new GameController(gameState, eventManager, experienceSystem, inventoryController);

        characterPanel = new CharacterPanel(new CharacterController(gameState.getCharacters()), this);
        inventoryPanel = new InventoryPanel(inventoryController, this);
        questPanel = new QuestPanel(new QuestController(gameState.getQuests(), gameState.getCharacters()), this);
        adventurePanel = new AdventurePanel(gameController, this);
        eventManager.subscribe(adventurePanel);

        tabbedPane.addTab("Personajes", characterPanel);
        tabbedPane.addTab("Inventario", inventoryPanel);
        tabbedPane.addTab("Misiones", questPanel);
        tabbedPane.addTab("Aventura", adventurePanel);
    }

    // nueva partida: se borra todo y se crean las 3 misiones del juego
    public void startNewGame() {
        replaceState(new GameState());
        gameController.createDefaultQuests();
        currentFile = null;
        modified = false;
        updateStatus();
        refreshAll();
        txtInfo.append("Se empezó una partida nueva.\n");
    }

    // regresa true si se pudo cargar la partida
    public boolean loadGameFromFile() {
        JFileChooser chooser = new JFileChooser(saveFolder);
        if (chooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) {
            return false;
        }

        String path = chooser.getSelectedFile().getAbsolutePath();
        if (!persistence.fileExists(path)) {
            showError("El archivo seleccionado no existe.");
            return false;
        }

        try {
            GameState loaded = persistence.loadGame(path);
            // solo se cambian los datos si la carga salió bien
            replaceState(loaded);
            currentFile = path;
            modified = false;
            updateStatus();
            refreshAll();
            txtInfo.append("Partida cargada desde " + path + "\n");
            JOptionPane.showMessageDialog(this, "La partida se cargó correctamente.");
            return true;
        } catch (FileNotFoundException e) {
            showError("No se encontró el archivo: " + e.getMessage());
        } catch (InvalidClassException e) {
            showError("La partida se guardó con una versión diferente del juego y no se puede cargar.");
        } catch (StreamCorruptedException e) {
            showError("El archivo no es una partida válida o está dañado.");
        } catch (IOException e) {
            showError("Error al leer la partida: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            showError("No se pudo recuperar un objeto de la partida: " + e.getMessage());
        }
        return false;
    }

    // los paneles llaman a este método cada vez que cambian algo
    public void addInfo(String message) {
        txtInfo.append(message + "\n");
        modified = true;
        updateStatus();
    }

    private void updateStatus() {
        if (modified) {
            lblStatus.setText("Estado: cambios sin guardar");
        } else if (currentFile != null) {
            lblStatus.setText("Estado: guardado (" + new File(currentFile).getName() + ")");
        } else {
            lblStatus.setText("Estado: partida nueva");
        }
    }

    private void refreshAll() {
        characterPanel.refreshData();
        inventoryPanel.refreshData();
        questPanel.refreshData();
        adventurePanel.refreshData();
    }

    // se vacían los repositorios antes de copiar los nuevos datos para no duplicar registros
    private void replaceState(GameState newState) {
        gameState.getCharacters().clear();
        gameState.getQuests().clear();

        for (Character character : newState.getCharacters().getAll()) {
            gameState.getCharacters().add(character);
        }
        for (Quest quest : newState.getQuests().getAll()) {
            gameState.getQuests().add(quest);
        }
        gameState.setPlayer(newState.getPlayer());
        gameState.setCurrentLocation(newState.getCurrentLocation());
        gameController.cancelCombat();
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlSave = new javax.swing.JPanel();
        btnSave = new javax.swing.JButton();
        btnLoad = new javax.swing.JButton();
        btnNew = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        lblStatus = new javax.swing.JLabel();
        tabbedPane = new javax.swing.JTabbedPane();
        lblInfo = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtInfo = new javax.swing.JTextArea();
        jMenuBar1 = new javax.swing.JMenuBar();
        mnuFile = new javax.swing.JMenu();
        mniExit = new javax.swing.JMenuItem();
        mnuNavigation = new javax.swing.JMenu();
        mniCharacters = new javax.swing.JMenuItem();
        mniInventory = new javax.swing.JMenuItem();
        mniQuests = new javax.swing.JMenuItem();
        mniAdventure = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("RPG POO");

        pnlSave.setBorder(javax.swing.BorderFactory.createTitledBorder("Partida"));
        pnlSave.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        btnSave.setText("Guardar partida");
        btnSave.addActionListener(this::btnSaveActionPerformed);
        pnlSave.add(btnSave);

        btnLoad.setText("Cargar partida");
        btnLoad.addActionListener(this::btnLoadActionPerformed);
        pnlSave.add(btnLoad);

        btnNew.setText("Nueva partida");
        btnNew.addActionListener(this::btnNewActionPerformed);
        pnlSave.add(btnNew);

        btnDelete.setText("Eliminar partida");
        btnDelete.addActionListener(this::btnDeleteActionPerformed);
        pnlSave.add(btnDelete);

        lblStatus.setText("Estado: partida nueva");
        pnlSave.add(lblStatus);

        tabbedPane.addChangeListener(this::tabbedPaneStateChanged);

        lblInfo.setText("Información del sistema:");

        txtInfo.setEditable(false);
        txtInfo.setColumns(20);
        txtInfo.setRows(5);
        jScrollPane1.setViewportView(txtInfo);

        mnuFile.setText("Archivo");

        mniExit.setText("Salir");
        mniExit.addActionListener(this::mniExitActionPerformed);
        mnuFile.add(mniExit);

        jMenuBar1.add(mnuFile);

        mnuNavigation.setText("Navegación");

        mniCharacters.setText("Personajes");
        mniCharacters.addActionListener(this::mniCharactersActionPerformed);
        mnuNavigation.add(mniCharacters);

        mniInventory.setText("Inventario");
        mniInventory.addActionListener(this::mniInventoryActionPerformed);
        mnuNavigation.add(mniInventory);

        mniQuests.setText("Misiones");
        mniQuests.addActionListener(this::mniQuestsActionPerformed);
        mnuNavigation.add(mniQuests);

        mniAdventure.setText("Aventura");
        mniAdventure.addActionListener(this::mniAdventureActionPerformed);
        mnuNavigation.add(mniAdventure);

        jMenuBar1.add(mnuNavigation);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlSave, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(tabbedPane, javax.swing.GroupLayout.DEFAULT_SIZE, 960, Short.MAX_VALUE)
                    .addComponent(lblInfo)
                    .addComponent(jScrollPane1))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlSave, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tabbedPane, javax.swing.GroupLayout.DEFAULT_SIZE, 560, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblInfo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void tabbedPaneStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_tabbedPaneStateChanged
        // se actualiza la pestaña que se abre
        if (tabbedPane.getSelectedIndex() == 0) {
            characterPanel.refreshData();
        } else if (tabbedPane.getSelectedIndex() == 1) {
            inventoryPanel.refreshData();
        } else if (tabbedPane.getSelectedIndex() == 2) {
            questPanel.refreshData();
        } else if (tabbedPane.getSelectedIndex() == 3) {
            adventurePanel.refreshData();
        }
    }//GEN-LAST:event_tabbedPaneStateChanged

    private void mniExitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniExitActionPerformed
        System.exit(0);
    }//GEN-LAST:event_mniExitActionPerformed

    private void mniCharactersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniCharactersActionPerformed
        tabbedPane.setSelectedIndex(0);
    }//GEN-LAST:event_mniCharactersActionPerformed

    private void mniInventoryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniInventoryActionPerformed
        tabbedPane.setSelectedIndex(1);
    }//GEN-LAST:event_mniInventoryActionPerformed

    private void mniQuestsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniQuestsActionPerformed
        tabbedPane.setSelectedIndex(2);
    }//GEN-LAST:event_mniQuestsActionPerformed

    private void mniAdventureActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniAdventureActionPerformed
        tabbedPane.setSelectedIndex(3);
    }//GEN-LAST:event_mniAdventureActionPerformed

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed
        JFileChooser chooser = new JFileChooser(saveFolder);
        if (currentFile != null) {
            chooser.setSelectedFile(new File(currentFile));
        }
        if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        String path = chooser.getSelectedFile().getAbsolutePath();
        if (!path.endsWith(".dat")) {
            path = path + ".dat";
        }

        try {
            persistence.saveGame(gameState, path);
            currentFile = path;
            modified = false;
            updateStatus();
            txtInfo.append("Partida guardada en " + path + "\n");
            JOptionPane.showMessageDialog(this, "La partida se guardó correctamente.");
        } catch (NotSerializableException e) {
            showError("Hay un objeto que no se puede guardar: " + e.getMessage());
        } catch (FileNotFoundException e) {
            showError("No se pudo crear el archivo de guardado: " + e.getMessage());
        } catch (IOException e) {
            showError("Error al escribir la partida: " + e.getMessage());
        }
    }//GEN-LAST:event_btnSaveActionPerformed

    private void btnLoadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLoadActionPerformed
        loadGameFromFile();
    }//GEN-LAST:event_btnLoadActionPerformed

    private void btnNewActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNewActionPerformed
        if (modified) {
            int option = JOptionPane.showConfirmDialog(this,
                    "Hay cambios sin guardar. ¿Quieres empezar una partida nueva de todas formas?",
                    "Nueva partida", JOptionPane.YES_NO_OPTION);
            if (option != JOptionPane.YES_OPTION) {
                return;
            }
        }
        startNewGame();
    }//GEN-LAST:event_btnNewActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        JFileChooser chooser = new JFileChooser(saveFolder);
        if (currentFile != null) {
            chooser.setSelectedFile(new File(currentFile));
        }
        if (chooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        String path = chooser.getSelectedFile().getAbsolutePath();
        if (!persistence.fileExists(path)) {
            showError("El archivo seleccionado no existe.");
            return;
        }

        int option = JOptionPane.showConfirmDialog(this,
                "¿Seguro que quieres eliminar " + chooser.getSelectedFile().getName() + "?",
                "Eliminar partida", JOptionPane.YES_NO_OPTION);
        if (option != JOptionPane.YES_OPTION) {
            return;
        }

        if (persistence.deleteSave(path)) {
            // si se borró el archivo de la partida actual, los datos ya no están guardados
            if (path.equals(currentFile)) {
                currentFile = null;
                modified = true;
                updateStatus();
            }
            txtInfo.append("Partida eliminada: " + path + "\n");
            JOptionPane.showMessageDialog(this, "La partida se eliminó.");
        } else {
            showError("No se pudo eliminar el archivo.");
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnLoad;
    private javax.swing.JButton btnNew;
    private javax.swing.JButton btnSave;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblInfo;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JMenuItem mniAdventure;
    private javax.swing.JMenuItem mniCharacters;
    private javax.swing.JMenuItem mniExit;
    private javax.swing.JMenuItem mniInventory;
    private javax.swing.JMenuItem mniQuests;
    private javax.swing.JMenu mnuFile;
    private javax.swing.JMenu mnuNavigation;
    private javax.swing.JPanel pnlSave;
    private javax.swing.JTabbedPane tabbedPane;
    private javax.swing.JTextArea txtInfo;
    // End of variables declaration//GEN-END:variables
}
