package com.mycompany.proyectorpg_poo;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.StreamCorruptedException;

/**
 * Se encarga de guardar y cargar la partida en un archivo binario.
 *
 * @author LeoMija
 */
public class GamePersistence {

    public void saveGame(GameState state, String filePath) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filePath))) {
            out.writeObject(state);
        }
    }

    public GameState loadGame(String filePath) throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filePath))) {
            Object obj = in.readObject();
            if (!(obj instanceof GameState)) {
                throw new StreamCorruptedException("El archivo no contiene una partida.");
            }
            return (GameState) obj;
        }
    }

    public boolean fileExists(String filePath) {
        return new File(filePath).exists();
    }

    public boolean deleteSave(String filePath) {
        return new File(filePath).delete();
    }
}
