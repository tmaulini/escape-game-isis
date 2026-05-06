/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package engine;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.FileReader;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Scenario;

/**
 *
 * @author Thomas Maulini
 */
public class ScenarioLoader {
    // code pris des TP
    public static Scenario lireJson(String fullPath) throws Exception {
        Scenario scenario = null;
        Gson gson = new GsonBuilder().create();
        try (var reader = new FileReader(fullPath)) {
            scenario = gson.fromJson(reader, Scenario.class); // CONVERTISSAGE DE LA DONNEE en OBJET
        } catch (IOException ex) {
            Logger.getLogger(ScenarioLoader.class.getName()).log(Level.SEVERE, null, ex);
        }
        return scenario;
    }
}
