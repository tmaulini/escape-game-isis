/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package engine;

import java.io.File;
import model.Scenario;

public class GameManager {

    private String pseudo;
    private Scenario scenarioActuel;
    private File dossierScenario;

    public void chargerScenario(File dossier) throws Exception {
        // Vérification si dossier valide
        if (!dossier.exists() || !dossier.isDirectory()) {
            throw new Exception("Le chemin sélectionné n'est pas un dossier valide.");
        }
        
        // Vérification fichier manifest.json
        File manifest = new File(dossier, "manifest.json");
        if (!manifest.exists()) {
            throw new Exception("Fichier 'manifest.json' manquant dans : " + dossier.getName());
        }

        this.dossierScenario = dossier;
        this.scenarioActuel = ScenarioLoader.lireJson(manifest.getAbsolutePath());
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
