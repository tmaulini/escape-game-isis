/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package engine;

import java.io.File;
import model.Scenario;

/**
 *
 * @author Thomas Maulini
 */
public class GameManager {
    private String pseudo;
    private Scenario scenarioActuel;
    private File dossierScenario;
    
    public void chargerScenario(File dossier) {
        this.dossierScenario = dossier;
        String chemin = dossier.getAbsolutePath() + File.separator + "manifest.json";
        this.scenarioActuel = ScenarioLoader.lireJson(chemin);
    }

    public void setPseudo(String pseudo) {
        this.pseudo = pseudo;
    }

    public String getPseudo() {
        return pseudo;
    }

    public Scenario getScenarioActuel() {
        return scenarioActuel;
    }

    public File getDossierScenario() {
        return dossierScenario;
    }
}